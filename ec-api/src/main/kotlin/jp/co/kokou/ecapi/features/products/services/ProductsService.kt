package jp.co.kokou.ecapi.features.products.services

import jp.co.kokou.ecapi.features.products.commands.CreateProductCommand
import jp.co.kokou.ecapi.features.products.commands.DeleteProductCommand
import jp.co.kokou.ecapi.features.products.commands.UpdateProductCommand
import jp.co.kokou.ecapi.features.products.dao.ProductCategoriesDao
import jp.co.kokou.ecapi.features.products.dao.ProductsDao
import jp.co.kokou.ecapi.features.products.mappers.toProductWithCategories
import jp.co.kokou.ecapi.features.products.models.ProductWithCategories
import jp.co.kokou.ecapi.features.products.results.Created
import jp.co.kokou.ecapi.features.products.results.Deleted
import jp.co.kokou.ecapi.features.products.results.Updated
import jp.co.kokou.ecapi.features.products.validators.ProductCommandValidator
import jp.co.kokou.ecapi.shared.values.TypedResult
import jp.co.kokou.ecapi.shared.values.ValidationError
import jp.co.kokou.ecapi.shared.values.ValidationErrors
import jp.co.kokou.ecapi.shared.values.zipError
import org.springframework.stereotype.Service
import org.springframework.transaction.support.TransactionTemplate

interface ProductsService {
    fun selectAll(): List<ProductWithCategories>

    fun selectById(id: Long): ProductWithCategories?

    fun create(createCommand: CreateProductCommand): TypedResult<Created, ValidationErrors>

    fun update(updateCommand: UpdateProductCommand): TypedResult<Updated, ValidationErrors>

    fun delete(deleteCommand: DeleteProductCommand): TypedResult<Deleted, ValidationErrors>
}

@Service
class BasicProductsService(
    private val productsDao: ProductsDao,
    private val productCategoriesDao: ProductCategoriesDao,
    private val validator: ProductCommandValidator,
    private val tx: TransactionTemplate,
) : ProductsService {
    override fun selectAll(): List<ProductWithCategories> =
        productsDao.selectAll().toProductWithCategories()

    override fun selectById(id: Long): ProductWithCategories? {
        val products = productsDao.selectById(id).toProductWithCategories()
        return products.singleOrNull()
    }

    override fun create(
        createCommand: CreateProductCommand,
    ): TypedResult<Created, ValidationErrors> =
        tx.execute {
            // validate sku (unique)
            val skuResult = validator.validateSku(createCommand.sku)
            val categoryNamesResult = validator.validateCategoryNames(createCommand.categoryNames)
            val validationErrors =
                zipError(
                    skuResult,
                    categoryNamesResult,
                ) { e1, e2 -> ValidationErrors(e1, e2) }.errorOrNull()
            if (validationErrors != null) {
                return@execute TypedResult.Failure(validationErrors)
            }

            // create product
            val productId = productsDao.insert(createCommand)
            // add product's category
            productCategoriesDao.insertNames(productId, createCommand.categoryNames)
            // get created product data
            val row = productsDao.selectById(productId)
            val product = row.toProductWithCategories().single()

            return@execute TypedResult.Success(Created(product))
        }

    override fun update(
        updateCommand: UpdateProductCommand,
    ): TypedResult<Updated, ValidationErrors> =
        tx.execute {
            // validate product existence
            val idResult = validator.validateProductId(updateCommand.id)
            val categoryNamesResult = validator.validateCategoryNames(updateCommand.categoryNames)
            val validationErrors =
                zipError(
                    idResult,
                    categoryNamesResult,
                ) { e1, e2 -> ValidationErrors(e1, e2) }.errorOrNull()
            if (validationErrors != null) {
                return@execute TypedResult.Failure(validationErrors)
            }

            // update product
            val affectedRows = productsDao.update(updateCommand)
            if (affectedRows == 0) {
                val error =
                    ValidationError("id", "product of id = ${updateCommand.id} is not exists.")
                return@execute TypedResult.Failure(ValidationErrors(error))
            }
            // delete associations
            productCategoriesDao.clearNames(updateCommand.id)
            // add categories
            productCategoriesDao.insertNames(updateCommand.id, updateCommand.categoryNames)
            // get updated product
            val row = productsDao.selectById(updateCommand.id)
            val product = row.toProductWithCategories().single()

            return@execute TypedResult.Success(Updated(product))
        }

    override fun delete(
        deleteCommand: DeleteProductCommand,
    ): TypedResult<Deleted, ValidationErrors> =
        tx.execute {
            val productId = deleteCommand.id

            // delete product
            val affectedRows = productsDao.deleteById(productId)
            if (affectedRows == 0) {
                val error =
                    ValidationError("id", "product of id = $productId is not exists.")
                return@execute TypedResult.Failure(ValidationErrors(error))
            }

            return@execute TypedResult.Success(Deleted())
        }
}
