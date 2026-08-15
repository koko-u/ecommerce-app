package jp.co.kokou.ecapi.features.products.models

class Category(
    val id: Long,
    val name: String,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Category) return false

        return this.id == other.id
    }

    override fun hashCode(): Int = id.hashCode()
}

class CategoryWithProducts(
    val id: Long,
    val name: String,
    vararg products: Product,
) {
    val products = products.toMutableList()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is CategoryWithProducts) return false

        return this.id == other.id
    }

    override fun hashCode(): Int = id.hashCode()
}
