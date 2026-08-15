package jp.co.kokou.ecapi.features.products.mappers

import jp.co.kokou.ecapi.features.products.models.CategoryWithProducts
import jp.co.kokou.ecapi.features.products.models.Product
import jp.co.kokou.ecapi.features.products.rows.CategoryWithProductRow

fun CategoryWithProductRow.toCategoryWithProducts(): CategoryWithProducts =
    CategoryWithProducts(
        id = this.id,
        name = this.name,
    )

fun CategoryWithProductRow.toProduct(): Product? {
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

fun List<CategoryWithProductRow>.toCategoryWithProducts(): List<CategoryWithProducts> =
    this.groupBy { it.toCategoryWithProducts() }.map { (category, rows) ->
        rows.mapNotNull { it.toProduct() }.forEach {
            category.products.add(it)
        }
        category
    }
