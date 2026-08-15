package jp.co.kokou.ecapi.features.products.commands

import java.math.BigDecimal

data class UpdateProductCommand(
    val id: Long,
    val name: String,
    val description: String?,
    val unitPrice: BigDecimal,
    val imageUrl: String?,
    val isActive: Boolean,
    val unitsInStock: Int = 0,
    val categoryNames: List<String>,
)
