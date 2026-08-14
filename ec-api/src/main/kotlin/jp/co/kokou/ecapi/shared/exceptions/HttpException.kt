package jp.co.kokou.ecapi.shared.exceptions

import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatusCode

sealed class HttpApiException(
    val statusCode: HttpStatusCode,
    message: String? = null,
) : RuntimeException(message)

class BadRequestException(
    message: String? = null,
) : HttpApiException(HttpStatus.BAD_REQUEST, message)

class UnauthorizedException(
    message: String? = null,
) : HttpApiException(HttpStatus.UNAUTHORIZED, message)

class ForbiddenException(
    message: String? = null,
) : HttpApiException(HttpStatus.FORBIDDEN, message)

class NotFoundException(
    message: String? = null,
) : HttpApiException(HttpStatus.NOT_FOUND, message)

class ConflictException(
    message: String? = null,
) : HttpApiException(HttpStatus.CONFLICT, message)
