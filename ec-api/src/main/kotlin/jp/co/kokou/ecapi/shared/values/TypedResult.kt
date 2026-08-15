package jp.co.kokou.ecapi.shared.values

sealed class TypedResult<out T, out E> {
    data class Success<T>(
        val value: T,
    ) : TypedResult<T, Nothing>()

    data class Failure<E>(
        val error: E,
    ) : TypedResult<Nothing, E>()

    fun isSuccess(): Boolean = this is Success

    fun isFailure(): Boolean = this is Failure

    fun getOrNull(): T? = (this as? Success)?.value

    fun errorOrNull(): E? = (this as? Failure)?.error

    fun <U> map(transform: (T) -> U): TypedResult<U, E> =
        when (this) {
            is Success -> Success(transform(value))
            is Failure -> this
        }

    fun <U> mapError(transform: (E) -> U): TypedResult<T, U> =
        when (this) {
            is Success -> this
            is Failure -> Failure(transform(error))
        }
}

fun <T1, T2, U, E> zip(
    r1: TypedResult<T1, E>,
    r2: TypedResult<T2, E>,
    zipper: (T1, T2) -> U,
): TypedResult<U, E> =
    when (r1) {
        is TypedResult.Success -> r2.map { zipper(r1.value, it) }
        is TypedResult.Failure -> r1
    }

fun <T, E1, E2, U> zipError(
    r1: TypedResult<T, E1>,
    r2: TypedResult<T, E2>,
    zipper: (E1, E2) -> U,
): TypedResult<T, U> =
    when (r1) {
        is TypedResult.Failure -> r2.mapError { zipper(r1.error, it) }
        is TypedResult.Success -> r1
    }
