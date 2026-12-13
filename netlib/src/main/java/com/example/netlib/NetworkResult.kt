package com.example.netlib

/**
 * Краткое описание: обёртка результата запроса и типизированные ошибки сетевого слоя.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
sealed class ApiError : Exception() {
    class Http(val code: Int, message: String) : ApiError()   // сервер вернул 4xx/5xx
    object NoConnection : ApiError()                           // нет интернета
    class Parsing(cause: Throwable) : ApiError()               // ответ не разобрался
    class Unknown(cause: Throwable) : ApiError()               // прочее
}

sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Failure(val error: ApiError) : NetworkResult<Nothing>()
}
