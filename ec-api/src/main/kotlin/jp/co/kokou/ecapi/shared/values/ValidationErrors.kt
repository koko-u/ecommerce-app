package jp.co.kokou.ecapi.shared.values

class ValidationErrors(
    vararg errors: ValidationError,
) {
    val errors = errors.toList()
}

data class ValidationError(
    val fieldName: String,
    val errorMessage: String,
)
