package jp.co.kokou.ecapi.features.products.services

import jp.co.kokou.ecapi.features.products.dao.ProductsDao
import jp.co.kokou.ecapi.features.products.mappers.toProducts
import jp.co.kokou.ecapi.features.products.models.Product
import org.springframework.stereotype.Service

@Service
class ProductsService(
    private val dao: ProductsDao,
) {
    fun selectAll(): List<Product> = dao.selectAll().toProducts()

    fun selectById(id: Int): Product? {
        val products = dao.selectById(id).toProducts()
        return products.singleOrNull()
    }
}
