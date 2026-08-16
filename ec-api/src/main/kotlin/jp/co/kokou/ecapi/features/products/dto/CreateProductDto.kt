package jp.co.kokou.ecapi.features.products.dto

import jakarta.validation.constraints.Digits
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PositiveOrZero
import jp.co.kokou.ecapi.features.products.commands.CreateProductCommand
import org.hibernate.validator.constraints.Length
import java.math.BigDecimal

data class CreateProductDto(
    @field:NotBlank
    @field:Length(max = 255)
    val sku: String?,
    @field:NotBlank
    @field:Length(max = 255)
    val name: String?,
    @field:Length(max = 4000)
    val description: String?,
    @field:NotNull
    @field:Digits(integer = 11, fraction = 2)
    @field:PositiveOrZero
    val unitPrice: BigDecimal?,
    @field:Length(max = 2048)
    val imageUrl: String?,
    val isActive: Boolean? = true,
    @field:NotNull
    @field:PositiveOrZero
    @field:Max(1_000_000)
    val unitsInStock: Int? = 0,
    val categoryNames: List<@NotEmpty String>? = emptyList(),
)

fun CreateProductDto.toCommand(): CreateProductCommand =
    CreateProductCommand(
        sku = requireNotNull(sku),
        name = requireNotNull(name),
        description = description,
        unitPrice = requireNotNull(unitPrice),
        imageUrl = imageUrl,
        isActive = isActive ?: true,
        unitsInStock = unitsInStock ?: 0,
        categoryNames = categoryNames ?: emptyList(),
    )
