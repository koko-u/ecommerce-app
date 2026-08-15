package jp.co.kokou.ecapi.config

import io.swagger.v3.core.converter.AnnotatedType
import io.swagger.v3.core.converter.ModelConverters
import io.swagger.v3.oas.models.Operation
import io.swagger.v3.oas.models.media.Content
import io.swagger.v3.oas.models.media.MediaType
import io.swagger.v3.oas.models.responses.ApiResponse
import jp.co.kokou.ecapi.shared.openapi.ApiBadRequest
import jp.co.kokou.ecapi.shared.openapi.ApiConflict
import jp.co.kokou.ecapi.shared.openapi.ApiCreated
import jp.co.kokou.ecapi.shared.openapi.ApiForbidden
import jp.co.kokou.ecapi.shared.openapi.ApiNoContent
import jp.co.kokou.ecapi.shared.openapi.ApiNotFound
import jp.co.kokou.ecapi.shared.openapi.ApiUnauthorized
import org.springdoc.core.customizers.OperationCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail

@Configuration
class OpenApiConfig {
    @Bean
    fun apiResponseCustomizer(): OperationCustomizer =
        OperationCustomizer { operation: Operation, handlerMethod ->

            if (handlerMethod.hasMethodAnnotation(ApiNotFound::class.java)) {
                operation.appendResponse(HttpStatus.NOT_FOUND)
            }
            if (handlerMethod.hasMethodAnnotation(ApiBadRequest::class.java)) {
                operation.appendResponse(HttpStatus.BAD_REQUEST)
            }
            if (handlerMethod.hasMethodAnnotation(ApiUnauthorized::class.java)) {
                operation.appendResponse(HttpStatus.UNAUTHORIZED)
            }
            if (handlerMethod.hasMethodAnnotation(ApiForbidden::class.java)) {
                operation.appendResponse(HttpStatus.FORBIDDEN)
            }
            if (handlerMethod.hasMethodAnnotation(ApiConflict::class.java)) {
                operation.appendResponse(HttpStatus.CONFLICT)
            }
            if (handlerMethod.hasMethodAnnotation(ApiNoContent::class.java)) {
                operation.responses.addApiResponse(
                    HttpStatus.NO_CONTENT.value().toString(),
                    ApiResponse().description("No Content"),
                )
                operation.responses.remove(HttpStatus.OK.value().toString())
            }
            if (handlerMethod.hasMethodAnnotation(ApiCreated::class.java)) {
                val apiCreated = handlerMethod.getMethodAnnotation(ApiCreated::class.java)!!

                val bodyResolvedSchema =
                    ModelConverters
                        .getInstance()
                        .resolveAsResolvedSchema(
                            AnnotatedType(apiCreated.bodyType.java)
                                .resolveAsRef(false),
                        )

                operation.responses.addApiResponse(
                    HttpStatus.CREATED.value().toString(),
                    ApiResponse()
                        .description(HttpStatus.CREATED.reasonPhrase)
                        .content(
                            Content().addMediaType(
                                "application/json",
                                MediaType().schema(bodyResolvedSchema.schema),
                            ),
                        ),
                )

                operation.responses.remove(HttpStatus.OK.value().toString())
            }

            operation
        }

    private fun Operation.appendResponse(status: HttpStatus) {
        val problemDetailResolvedSchema =
            ModelConverters
                .getInstance()
                .resolveAsResolvedSchema(
                    AnnotatedType(ProblemDetail::class.java)
                        .resolveAsRef(false),
                )

        this.responses.addApiResponse(
            status.value().toString(),
            ApiResponse()
                .description(status.reasonPhrase)
                .content(
                    Content().addMediaType(
                        "application/problem+json",
                        MediaType().schema(problemDetailResolvedSchema.schema),
                    ),
                ),
        )
    }
}
