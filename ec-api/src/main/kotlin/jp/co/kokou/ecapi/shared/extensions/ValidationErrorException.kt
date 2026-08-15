package jp.co.kokou.ecapi.shared.extensions

import jp.co.kokou.ecapi.shared.values.ValidationErrors

class ValidationErrorException(
    val validationErrors: ValidationErrors,
) : Exception() {
    override val message: String
        get() =
            validationErrors.errors.joinToString("\n") {
                "${it.fieldName}: ${it.errorMessage}"
            }
}
