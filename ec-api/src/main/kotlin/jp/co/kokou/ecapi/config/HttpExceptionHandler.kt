package jp.co.kokou.ecapi.config

import jp.co.kokou.ecapi.shared.exceptions.HttpApiException
import jp.co.kokou.ecapi.shared.extensions.ValidationErrorException
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class HttpExceptionHandler {
    @ExceptionHandler(HttpApiException::class)
    fun handleHttpApiException(ex: HttpApiException): ResponseEntity<ProblemDetail> {
        val body =
            ProblemDetail.forStatusAndDetail(
                ex.statusCode,
                ex.message ?: ex.statusCode.toString(),
            )
        return ResponseEntity(body, ex.statusCode)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleMethodArgumentNotValidException(
        ex: MethodArgumentNotValidException,
    ): ResponseEntity<ProblemDetail> {
        val body =
            ProblemDetail.forStatusAndDetail(
                ex.statusCode,
                ex.message,
            )
        ex.fieldErrors.forEach { err ->
            body.properties?.put(err.field, err.defaultMessage ?: "")
        }

        return ResponseEntity(body, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(ValidationErrorException::class)
    fun handleValidationErrorException(
        ex: ValidationErrorException,
    ): ResponseEntity<ProblemDetail> {
        val body =
            ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                ex.message,
            )
        ex.validationErrors.errors.forEach { err ->
            body.properties?.put(err.fieldName, err.errorMessage)
        }

        return ResponseEntity(body, HttpStatus.BAD_REQUEST)
    }
}
