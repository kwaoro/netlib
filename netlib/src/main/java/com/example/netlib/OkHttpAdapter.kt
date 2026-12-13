package com.example.netlib

import android.util.Log
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

/**
 * Краткое описание: реализация HttpClient на OkHttp. Отвечает только за выполнение
 * HTTP-запросов (Single Responsibility). Заменяема на другой клиент без правок приложения.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class OkHttpAdapter(
    private val tokenProvider: TokenProvider,
    private val baseUrl: String = NetworkConfig.BASE_URL
) : HttpClient {

    private val client = OkHttpClient.Builder()
        .connectTimeout(NetworkConfig.CONNECT_TIMEOUT_SEC, TimeUnit.SECONDS)
        .readTimeout(NetworkConfig.READ_TIMEOUT_SEC, TimeUnit.SECONDS)
        .addInterceptor(AuthInterceptor(tokenProvider))
        .build()

    private val json = "application/json".toMediaType()

    override fun get(path: String, headers: Map<String, String>): ApiResponse =
        execute(Request.Builder().url(baseUrl + path).get(), headers)

    override fun post(path: String, body: String?, headers: Map<String, String>): ApiResponse =
        execute(
            Request.Builder().url(baseUrl + path)
                .post((body ?: "{}").toRequestBody(json)),
            headers
        )

    override fun put(path: String, body: String?, headers: Map<String, String>): ApiResponse =
        execute(
            Request.Builder().url(baseUrl + path)
                .put((body ?: "{}").toRequestBody(json)),
            headers
        )

    override fun delete(path: String, headers: Map<String, String>): ApiResponse =
        execute(
            Request.Builder().url(baseUrl + path).delete(),
            headers
        )

    private fun execute(builder: Request.Builder, headers: Map<String, String>): ApiResponse {
        headers.forEach { (k, v) -> builder.header(k, v) }
        val request = builder.build()
        Log.i("[OkHttpAdapter]", "Запрос — ${request.method} ${request.url}")
        return try {
            client.newCall(request).execute().use { response ->
                val body = response.body?.string() ?: ""
                Log.d("[OkHttpAdapter]", "Ответ — ${response.code} $body")
                ApiResponse(response.code, body)
            }
        } catch (e: Exception) {
            Log.e("[OkHttpAdapter]", "Ошибка — ${e.javaClass.simpleName}: ${e.message}")
            throw ErrorHandler.map(e)
        }
    }
}
