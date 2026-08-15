package jp.co.kokou.ecapi.features.products.mappers

import jp.co.kokou.ecapi.features.products.models.Category
import jp.co.kokou.ecapi.features.products.models.ProductWithCategories
import jp.co.kokou.ecapi.features.products.rows.ProductWithCategoryRow

fun ProductWithCategoryRow.toProductWithCategories(): ProductWithCategories =
    ProductWithCategories(
        id = this.id,
        sku = this.sku,
        name = this.name,
        description = this.description,
        unitPrice = this.unitPrice,
        imageUrl = this.imageUrl,
        isActive = this.isActive,
        unitsInStock = this.unitsInStock,
    )

fun ProductWithCategoryRow.toCategory(): Category? {
    if (this.categoryId == null || this.categoryName == null) return null

    return Category(id = this.categoryId, name = this.categoryName)
}

fun List<ProductWithCategoryRow>.toProductWithCategories(): List<ProductWithCategories> =
    this.groupBy { it.toProductWithCategories() }.map { (product, rows) ->
        rows.mapNotNull { it.toCategory() }.forEach {
            product.categories.add(it)
        }
        product
    }
