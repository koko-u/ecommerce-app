package jp.co.kokou.ecapi.features.products.services

import jp.co.kokou.ecapi.features.products.commands.CreateProductCommand
import jp.co.kokou.ecapi.features.products.commands.UpdateProductCommand
import jp.co.kokou.ecapi.features.products.dao.CategoriesDao
import jp.co.kokou.ecapi.features.products.dao.ProductCategoriesDao
import jp.co.kokou.ecapi.features.products.dao.ProductsDao
import jp.co.kokou.ecapi.features.products.mappers.toProductWithCategories
import jp.co.kokou.ecapi.features.products.models.ProductWithCategories
import jp.co.kokou.ecapi.features.products.results.CreateProductResult
import jp.co.kokou.ecapi.features.products.results.UpdateProductResult
import jp.co.kokou.ecapi.shared.values.TypedResult
import org.springframework.stereotype.Service
import org.springframework.transaction.support.TransactionTemplate

@Service
class ProductsService(
    private val productsDao: ProductsDao,
    private val categoriesDao: CategoriesDao,
    private val productCategoriesDao: ProductCategoriesDao,
    private val tx: TransactionTemplate,
) {
    fun selectAll(): List<ProductWithCategories> = productsDao.selectAll().toProductWithCategories()

    fun selectById(id: Long): ProductWithCategories? {
        val products = productsDao.selectById(id).toProductWithCategories()
        return products.singleOrNull()
    }

    fun create(createCommand: CreateProductCommand): CreateProductResult =
        tx.execute {
            // validate sku (unique)
            val skuError = validateSku(createCommand.sku).errorOrNull()
            if (skuError != null) {
                return@execute CreateProductResult.Failure(
                    "sku",
                    skuError,
                )
            }

            // validate categoryNames (exists)
            val catNamesError = validateCategoryNames(createCommand.categoryNames).errorOrNull()
            if (catNamesError != null) {
                return@execute CreateProductResult.Failure(
                    "categoryNames",
                    catNamesError,
                )
            }

            // create product
            val productId = productsDao.insert(createCommand)
            // add product's category
            productCategoriesDao.insertNames(productId, createCommand.categoryNames)
            // get created product data
            val row = productsDao.selectById(productId)

            return@execute CreateProductResult.Success(row.toProductWithCategories().single())
        }

    fun update(updateCommand: UpdateProductCommand): UpdateProductResult =
        tx.execute {
            // validate product existence
            val idError = validateProductId(updateCommand.id).errorOrNull()
            if (idError != null) {
                return@execute UpdateProductResult.Failure(
                    "id",
                    idError,
                )
            }

            // validate categoryNames (exists)
            val catNamesError = validateCategoryNames(updateCommand.categoryNames).errorOrNull()
            if (catNamesError != null) {
                return@execute UpdateProductResult.Failure(
                    "categoryNames",
                    catNamesError,
                )
            }

            // update product
            productsDao.update(updateCommand)
            // delete associations
            productCategoriesDao.clearNames(updateCommand.id)
            // add categories
            productCategoriesDao.insertNames(updateCommand.id, updateCommand.categoryNames)
            // get updated product
            val row = productsDao.selectById(updateCommand.id)

            return@execute UpdateProductResult.Success(
                row.toProductWithCategories().single(),
            )
        }

    private fun validateProductId(id: Long): TypedResult<Unit, String> {
        val exists = productsDao.existsById(id)
        if (exists) {
            return TypedResult.Failure("product of id = $id is not exists.")
        }
        return TypedResult.Success(Unit)
    }

    private fun validateSku(sku: String): TypedResult<Unit, String> {
        val exists = productsDao.existsBySku(sku)
        if (exists) {
            return TypedResult.Failure("product of sku = $sku is already exists.")
        }
        return TypedResult.Success(Unit)
    }

    private fun validateCategoryNames(categoryNames: List<String>): TypedResult<Unit, String> {
        val notExists = categoriesDao.existsNames(categoryNames).filter { !it.exists }
        if (notExists.isNotEmpty()) {
            return TypedResult.Failure(
                "categoryNames = ${notExists.joinToString(", ")} is not exists.",
            )
        }
        return TypedResult.Success(Unit)
    }
}
