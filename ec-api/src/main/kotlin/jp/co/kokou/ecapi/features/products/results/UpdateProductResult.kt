package jp.co.kokou.ecapi.features.products.results

import jp.co.kokou.ecapi.features.products.models.ProductWithCategories

sealed interface UpdateProductResult {
    data class Success(
        val product: ProductWithCategories,
    ) : UpdateProductResult

    data class Failure(
        val fieldName: String,
        val errorMessage: String,
    ) : UpdateProductResult {
        override fun toString(): String = "Validation error: $fieldName - $errorMessage"
    }
}
