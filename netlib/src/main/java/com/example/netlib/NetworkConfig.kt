package com.example.netlib

/**
 * Краткое описание: конфигурация сетевого слоя — базовый URL и таймауты задаются здесь в одном месте (DRY).
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
object NetworkConfig {
    const val BASE_URL = "https://your-server.example.com/"
    const val CONNECT_TIMEOUT_SEC = 15L
    const val READ_TIMEOUT_SEC = 15L
}
