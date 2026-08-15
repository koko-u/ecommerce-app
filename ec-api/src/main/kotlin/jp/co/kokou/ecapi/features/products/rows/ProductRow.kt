package jp.co.kokou.ecapi.features.products.rows

import java.math.BigDecimal

data class ProductWithCategoryRow(
    val id: Long,
    val sku: String,
    val name: String,
    val description: String?,
    val unitPrice: BigDecimal,
    val imageUrl: String?,
    val isActive: Boolean,
    val unitsInStock: Int,
    val categoryId: Long?,
    val categoryName: String?,
)

data class ProductRow(
    val id: Long,
    val sku: String,
    val name: String,
    val description: String?,
    val unitPrice: BigDecimal,
    val imageUrl: String?,
    val isActive: Boolean,
    val unitsInStock: Int,
)
