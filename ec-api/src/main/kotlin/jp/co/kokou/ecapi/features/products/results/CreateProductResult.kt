package jp.co.kokou.ecapi.features.products.results

import jp.co.kokou.ecapi.features.products.models.ProductWithCategories

sealed interface CreateProductResult {
    data class Success(
        val product: ProductWithCategories,
    ) : CreateProductResult

    data class Failure(
        val fieldName: String,
        val errorMessage: String,
    ) : CreateProductResult {
        override fun toString(): String = "Validation error: $fieldName - $errorMessage"
    }
}
