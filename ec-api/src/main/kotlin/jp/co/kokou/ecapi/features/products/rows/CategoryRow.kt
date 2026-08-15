package jp.co.kokou.ecapi.features.products.rows

import java.math.BigDecimal

data class CategoryWithProductRow(
    val id: Long,
    val name: String,
    val productId: Long?,
    val productSku: String?,
    val productName: String?,
    val productDescription: String?,
    val productUnitPrice: BigDecimal?,
    val productImageUrl: String?,
    val productIsActive: Boolean?,
    val productUnitsInStock: Int?,
)

data class CategoryRow(
    val id: Long,
    val name: String,
)

data class ExistsCategoryName(
    val name: String,
    val exists: Boolean,
)
