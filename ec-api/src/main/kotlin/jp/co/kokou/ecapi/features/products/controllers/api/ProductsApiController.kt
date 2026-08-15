package jp.co.kokou.ecapi.features.products.controllers.api

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jp.co.kokou.ecapi.features.products.dto.CreateProductDto
import jp.co.kokou.ecapi.features.products.dto.toCommand
import jp.co.kokou.ecapi.features.products.models.ProductWithCategories
import jp.co.kokou.ecapi.features.products.results.Failure
import jp.co.kokou.ecapi.features.products.results.Success
import jp.co.kokou.ecapi.features.products.services.ProductsService
import jp.co.kokou.ecapi.shared.exceptions.BadRequestException
import jp.co.kokou.ecapi.shared.exceptions.NotFoundException
import jp.co.kokou.ecapi.shared.openapi.ApiBadRequest
import jp.co.kokou.ecapi.shared.openapi.ApiCreated
import jp.co.kokou.ecapi.shared.openapi.ApiNotFound
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.net.URI

@RestController
@RequestMapping("/products")
@Tag(name = "Products")
class ProductsApiController(
    private val productsService: ProductsService,
) {
    @GetMapping
    fun getProducts(): List<ProductWithCategories> = productsService.selectAll()

    @GetMapping("{id}")
    @ApiNotFound
    fun getProductById(
        @PathVariable id: Long,
    ): ProductWithCategories {
        val product =
            productsService.selectById(id)
                ?: throw NotFoundException("Product of id = $id is not found")

        return product
    }

    @PostMapping
    @ApiBadRequest
    @ApiCreated(ProductWithCategories::class)
    fun createProduct(
        @Valid @RequestBody createProductDto: CreateProductDto,
    ): ResponseEntity<ProductWithCategories> =
        when (val result = productsService.create(createProductDto.toCommand())) {
            is Failure -> {
                throw BadRequestException(result.toString())
            }

            is Success -> {
                val product = result.product
                val location = URI.create("/api/products/${product.id}")
                ResponseEntity.created(location).body(product)
            }
        }
}
