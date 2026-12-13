package com.example.netlib

import okhttp3.Interceptor
import okhttp3.Response

/**
 * Краткое описание: добавляет заголовок авторизации ко всем запросам автоматически (DRY).
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class AuthInterceptor(private val tokenProvider: TokenProvider) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = tokenProvider.getToken()
            ?.let { chain.request().newBuilder().header("Authorization", "Bearer $it").build() }
            ?: chain.request()
        return chain.proceed(request)
    }
}
