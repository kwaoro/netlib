package com.example.netlib

import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

/**
 * Краткое описание: централизованное преобразование исключений в типизированные
 * ошибки ApiError — единый механизм обработки для всех запросов (DRY).
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
object ErrorHandler {
    fun map(e: Throwable): ApiError = when (e) {
        is ApiError -> e
        is SocketTimeoutException, is UnknownHostException, is ConnectException -> ApiError.NoConnection
        is IOException -> ApiError.Unknown(e)
        else -> ApiError.Unknown(e)
    }

    fun map(code: Int, body: String): ApiError = ApiError.Http(code, body)
}
