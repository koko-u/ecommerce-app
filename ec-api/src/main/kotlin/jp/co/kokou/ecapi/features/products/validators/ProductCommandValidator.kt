package jp.co.kokou.ecapi.features.products.validators

import jp.co.kokou.ecapi.features.products.dao.CategoriesDao
import jp.co.kokou.ecapi.features.products.dao.ProductsDao
import jp.co.kokou.ecapi.shared.values.TypedResult
import jp.co.kokou.ecapi.shared.values.ValidationError
import org.springframework.stereotype.Component

interface ProductCommandValidator {
    fun validateProductId(id: Long): TypedResult<Unit, ValidationError>

    fun validateSku(sku: String): TypedResult<Unit, ValidationError>

    fun validateCategoryNames(categoryNames: List<String>): TypedResult<Unit, ValidationError>
}

@Component
class BasicProductCommandValidator(
    val productsDao: ProductsDao,
    val categoriesDao: CategoriesDao,
) : ProductCommandValidator {
    override fun validateProductId(id: Long): TypedResult<Unit, ValidationError> {
        val exists = productsDao.existsById(id)
        if (exists) {
            val error = ValidationError("id", "product of id = $id is not exists.")
            return TypedResult.Failure(error)
        }
        return TypedResult.Success(Unit)
    }

    override fun validateSku(sku: String): TypedResult<Unit, ValidationError> {
        val exists = productsDao.existsBySku(sku)
        if (exists) {
            val error = ValidationError("sku", "product of sku = $sku is already exists.")
            return TypedResult.Failure(error)
        }
        return TypedResult.Success(Unit)
    }

    override fun validateCategoryNames(
        categoryNames: List<String>,
    ): TypedResult<Unit, ValidationError> {
        val notExists = categoriesDao.existsNames(categoryNames).filter { !it.exists }
        if (notExists.isNotEmpty()) {
            val error =
                ValidationError(
                    "categoryNames",
                    "categoryNames = ${notExists.joinToString(", ")} is not exists.",
                )
            return TypedResult.Failure(error)
        }
        return TypedResult.Success(Unit)
    }
}
