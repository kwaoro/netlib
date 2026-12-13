package com.example.netlib

/**
 * Краткое описание: источник токена авторизации. Реализуется в приложении
 * (например, поверх SharedPreferences), библиотека знает только контракт.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
interface TokenProvider {
    fun getToken(): String?
}
