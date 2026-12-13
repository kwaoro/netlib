package com.example.netlib

/**
 * Краткое описание: интерфейс HTTP-клиента. Приложение зависит только от него,
 * реализация (OkHttp) заменяема (принципы L и D).
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
data class ApiResponse(val code: Int, val body: String)

interface HttpClient {
    fun get(path: String, headers: Map<String, String> = emptyMap()): ApiResponse
    fun post(path: String, body: String?, headers: Map<String, String> = emptyMap()): ApiResponse
    fun put(path: String, body: String?, headers: Map<String, String> = emptyMap()): ApiResponse
    fun delete(path: String, headers: Map<String, String> = emptyMap()): ApiResponse
}
