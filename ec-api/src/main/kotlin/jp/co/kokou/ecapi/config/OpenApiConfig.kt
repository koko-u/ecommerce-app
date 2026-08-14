package jp.co.kokou.ecapi.config

import io.swagger.v3.core.converter.AnnotatedType
import io.swagger.v3.core.converter.ModelConverters
import io.swagger.v3.core.converter.ResolvedSchema
import io.swagger.v3.oas.models.Operation
import io.swagger.v3.oas.models.media.Content
import io.swagger.v3.oas.models.media.MediaType
import io.swagger.v3.oas.models.responses.ApiResponse
import jp.co.kokou.ecapi.shared.openapi.*
import org.springdoc.core.customizers.OperationCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail

@Configuration
class OpenApiConfig {
    @Bean
    fun apiResponseCustomizer(): OperationCustomizer {
        val problemDetailResolvedSchema =
            ModelConverters
                .getInstance()
                .resolveAsResolvedSchema(
                    AnnotatedType(ProblemDetail::class.java)
                        .resolveAsRef(false),
                )

        return OperationCustomizer { operation: Operation, handlerMethod ->

            if (handlerMethod.hasMethodAnnotation(ApiNotFound::class.java)) {
                operation.appendResponse(HttpStatus.NOT_FOUND, problemDetailResolvedSchema)
            }
            if (handlerMethod.hasMethodAnnotation(ApiBadRequest::class.java)) {
                operation.appendResponse(HttpStatus.BAD_REQUEST, problemDetailResolvedSchema)
            }
            if (handlerMethod.hasMethodAnnotation(ApiUnauthorized::class.java)) {
                operation.appendResponse(HttpStatus.UNAUTHORIZED, problemDetailResolvedSchema)
            }
            if (handlerMethod.hasMethodAnnotation(ApiForbidden::class.java)) {
                operation.appendResponse(HttpStatus.FORBIDDEN, problemDetailResolvedSchema)
            }
            if (handlerMethod.hasMethodAnnotation(ApiConflict::class.java)) {
                operation.appendResponse(HttpStatus.CONFLICT, problemDetailResolvedSchema)
            }

            operation
        }
    }

    private fun Operation.appendResponse(
        status: HttpStatus,
        resolvedSchema: ResolvedSchema,
    ) {
        this.responses.addApiResponse(
            status.value().toString(),
            ApiResponse()
                .description(status.reasonPhrase)
                .content(
                    Content().addMediaType(
                        "application/problem+json",
                        MediaType().schema(resolvedSchema.schema),
                    ),
                ),
        )
    }
}
