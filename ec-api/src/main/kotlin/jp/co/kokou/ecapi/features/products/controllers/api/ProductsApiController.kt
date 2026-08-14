package jp.co.kokou.ecapi.features.products.controllers.api

import io.swagger.v3.oas.annotations.tags.Tag
import jp.co.kokou.ecapi.features.products.models.Product
import jp.co.kokou.ecapi.features.products.services.ProductsService
import jp.co.kokou.ecapi.shared.exceptions.NotFoundException
import jp.co.kokou.ecapi.shared.openapi.ApiNotFound
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/products")
@Tag(name = "Products")
class ProductsApiController(
    private val productsService: ProductsService,
) {
    @GetMapping
    fun getProducts(): List<Product> = productsService.selectAll()

    @GetMapping("{id}")
    @ApiNotFound
    fun getProductById(
        @PathVariable id: Int,
    ): Product {
        val product =
            productsService.selectById(id)
                ?: throw NotFoundException("Product of id = $id is not found")

        return product
    }
}
