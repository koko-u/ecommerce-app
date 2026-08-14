package jp.co.kokou.ecapi.features.products.mappers

import jp.co.kokou.ecapi.features.products.models.Category
import jp.co.kokou.ecapi.features.products.models.Product
import jp.co.kokou.ecapi.features.products.rows.ProductRow

fun ProductRow.toProduct(): Product =
    Product(
        id = this.id,
        sku = this.sku,
        name = this.name,
        description = this.description,
        unitPrice = this.unitPrice,
        imageUrl = this.imageUrl,
        isActive = this.isActive,
        unitsInStock = this.unitsInStock,
    )

fun ProductRow.toCategory(): Category? {
    if (this.categoryId == null || this.categoryName == null) return null

    return Category(id = this.categoryId, name = this.categoryName)
}

fun List<ProductRow>.toProducts(): List<Product> =
    this.groupBy { it.toProduct() }.map { (product, rows) ->
        rows.mapNotNull { it.toCategory() }.forEach {
            product.categories.add(it)
        }
        product
    }
