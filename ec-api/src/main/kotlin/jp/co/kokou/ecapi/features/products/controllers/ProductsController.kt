package jp.co.kokou.ecapi.features.products.controllers

import jp.co.kokou.ecapi.features.products.dao.ProductsDao
import jp.co.kokou.ecapi.features.products.mappers.toProducts
import jp.co.kokou.ecapi.features.products.models.Product
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/products")
class ProductsController(
    val dao: ProductsDao,
) {
    @GetMapping
    fun getProducts(): List<Product> = dao.selectAll().toProducts()
}
