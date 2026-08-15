package jp.co.kokou.ecapi.features.products.models

import java.math.BigDecimal

class Product(
    val id: Long,
    val name: String,
    val sku: String,
    val description: String?,
    val unitPrice: BigDecimal,
    val imageUrl: String?,
    val isActive: Boolean,
    val unitsInStock: Int,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Product) return false

        return this.id == other.id
    }

    override fun hashCode(): Int = id.hashCode()
}

class ProductWithCategories(
    val id: Long,
    val name: String,
    val sku: String,
    val description: String?,
    val unitPrice: BigDecimal,
    val imageUrl: String?,
    val isActive: Boolean,
    val unitsInStock: Int,
    vararg categories: Category,
) {
    val categories = categories.toMutableList()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ProductWithCategories) return false

        return this.id == other.id
    }

    override fun hashCode(): Int = id.hashCode()
}
