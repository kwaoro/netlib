package com.example.netlib

import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before

/**
 * Краткое описание: базовый класс тестов — поднимает MockWebServer и собирает
 * ApiClient, направленный на мок-сервер.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
open class TestBase {

    protected lateinit var server: MockWebServer
    protected lateinit var api: ApiClient

    @Before
    fun setUp() {
        server = MockWebServer()
        server.start()
        val http = OkHttpAdapter(
            tokenProvider = object : TokenProvider { override fun getToken(): String? = null },
            baseUrl = server.url("/").toString()
        )
        api = ApiClient(http)
    }

    @After
    fun tearDown() {
        server.shutdown()
    }
}
