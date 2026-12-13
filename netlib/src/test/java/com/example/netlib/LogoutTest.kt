package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест выхода — пустой ответ сервера корректно превращается в Success.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class LogoutTest : TestBase() {

    @Test
    fun logout_success_emptyBody() {
        // Предусловие: сервер возвращает 200 без тела (типично для logout)
        server.enqueue(MockResponse().setResponseCode(200))

        val result = api.logout()

        assertTrue(result is NetworkResult.Success)

        val recorded = server.takeRequest()
        assertEquals("/auth/logout", recorded.path)
        assertEquals("POST", recorded.method)
    }

    @Test
    fun logout_serverError_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(500).setBody("error"))
        val result = api.logout()
        assertTrue(result is NetworkResult.Failure)
        assertEquals(500, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
