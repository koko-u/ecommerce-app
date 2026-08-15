package jp.co.kokou.ecapi.features.products.services

import jp.co.kokou.ecapi.features.products.commands.CreateProductCommand
import jp.co.kokou.ecapi.features.products.dao.CategoriesDao
import jp.co.kokou.ecapi.features.products.dao.ProductCategoriesDao
import jp.co.kokou.ecapi.features.products.dao.ProductsDao
import jp.co.kokou.ecapi.features.products.mappers.toProductWithCategories
import jp.co.kokou.ecapi.features.products.models.ProductWithCategories
import jp.co.kokou.ecapi.features.products.results.CreateProductResult
import jp.co.kokou.ecapi.features.products.results.Failure
import jp.co.kokou.ecapi.features.products.results.Success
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
            val existsRow = productsDao.selectBySku(createCommand.sku)
            if (existsRow != null) {
                return@execute Failure(
                    "sku",
                    "product of sku = $createCommand.sku is already exists.",
                )
            }
            // validate categoryNames (exists)
            val existsNames =
                categoriesDao
                    .existsNames(
                        createCommand.categoryNames,
                    ).filter { !it.exists }
            if (existsNames.isNotEmpty()) {
                return@execute Failure(
                    "categoryNames",
                    "categoryNames = ${existsNames.joinToString(", ")} is not exists.",
                )
            }

            // create product
            val productId = productsDao.insert(createCommand)
            // add product's category
            productCategoriesDao.insertNames(productId, createCommand.categoryNames)
            // get created product data
            val row = productsDao.selectById(productId)

            return@execute Success(row.toProductWithCategories().single())
        }
}
