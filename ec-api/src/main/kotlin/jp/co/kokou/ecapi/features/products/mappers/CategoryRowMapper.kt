package jp.co.kokou.ecapi.features.products.mappers

import jp.co.kokou.ecapi.features.products.models.Category
import jp.co.kokou.ecapi.features.products.models.Product
import jp.co.kokou.ecapi.features.products.rows.CategoryRow

fun CategoryRow.toCategory(): Category =
    Category(
        id = this.id,
        name = this.name,
    )

fun CategoryRow.toProduct(): Product? {
    if (this.productId == null ||
        this.productSku == null ||
        this.productName == null ||
        this.productUnitPrice == null ||
        this.productIsActive == null ||
        this.productUnitsInStock == null
    ) {
        return null
    }

    return Product(
        id = this.productId,
        sku = this.productSku,
        name = this.productName,
        description = this.productDescription,
        unitPrice = this.productUnitPrice,
        imageUrl = this.productImageUrl,
        isActive = this.productIsActive,
        unitsInStock = this.productUnitsInStock,
    )
}

fun List<CategoryRow>.toCategories(): List<Category> =
    this.groupBy { it.toCategory() }.map { (category, rows) ->
        rows.mapNotNull { it.toProduct() }.forEach {
            category.products.add(it)
        }
        category
    }
