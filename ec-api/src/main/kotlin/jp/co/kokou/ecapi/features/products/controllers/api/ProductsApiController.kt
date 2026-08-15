package jp.co.kokou.ecapi.features.products.controllers.api

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jakarta.validation.constraints.Positive
import jp.co.kokou.ecapi.features.products.commands.DeleteProductCommand
import jp.co.kokou.ecapi.features.products.dto.CreateProductDto
import jp.co.kokou.ecapi.features.products.dto.UpdateProductDto
import jp.co.kokou.ecapi.features.products.dto.toCommand
import jp.co.kokou.ecapi.features.products.dto.toCommandWithId
import jp.co.kokou.ecapi.features.products.models.ProductWithCategories
import jp.co.kokou.ecapi.features.products.services.ProductsService
import jp.co.kokou.ecapi.shared.exceptions.NotFoundException
import jp.co.kokou.ecapi.shared.extensions.ValidationErrorException
import jp.co.kokou.ecapi.shared.openapi.ApiBadRequest
import jp.co.kokou.ecapi.shared.openapi.ApiCreated
import jp.co.kokou.ecapi.shared.openapi.ApiNoContent
import jp.co.kokou.ecapi.shared.openapi.ApiNotFound
import jp.co.kokou.ecapi.shared.values.TypedResult
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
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
            is TypedResult.Failure -> {
                throw ValidationErrorException(result.error)
            }

            is TypedResult.Success -> {
                val product = result.value.product
                val location = URI.create("/api/products/${product.id}")
                ResponseEntity.created(location).body(product)
            }
        }

    @PutMapping("{id}")
    @ApiBadRequest
    fun updateProduct(
        @PathVariable("id") @Positive id: Long,
        @Valid @RequestBody updateProductDto: UpdateProductDto,
    ): ResponseEntity<ProductWithCategories> =
        when (val result = productsService.update(updateProductDto.toCommandWithId(id))) {
            is TypedResult.Failure -> {
                throw ValidationErrorException(result.error)
            }

            is TypedResult.Success -> {
                ResponseEntity.ok(result.value.product)
            }
        }

    @DeleteMapping("{id}")
    @ApiBadRequest
    @ApiNoContent
    fun deleteProduct(
        @PathVariable("id") @Positive id: Long,
    ): ResponseEntity<Void> =
        when (val result = productsService.delete(DeleteProductCommand(id))) {
            is TypedResult.Failure -> {
                throw ValidationErrorException(result.error)
            }

            is TypedResult.Success -> {
                ResponseEntity.noContent().build()
            }
        }
}
