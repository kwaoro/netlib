package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест получения профиля — успешный GET с десериализацией (модуль Е, эталонный кейс).
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class GetProfileTest : TestBase() {

    @Test
    fun getProfile_success_parsesUser() {
        server.enqueue(
            MockResponse().setResponseCode(200)
                .setBody("""{"id":"123","name":"Scott Brown","email":"scott@mail.com"}""")
        )

        val result = api.getProfile("123")

        assertTrue(result is NetworkResult.Success)
        val user = (result as NetworkResult.Success).data
        assertEquals("123", user.id)
        assertEquals("Scott Brown", user.name)

        val recorded = server.takeRequest()
        assertEquals("/users/123", recorded.path)
        assertEquals("GET", recorded.method)
    }

    @Test
    fun getProfile_serverError_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(500).setBody("error"))
        val result = api.getProfile("123")
        assertTrue(result is NetworkResult.Failure)
        assertEquals(500, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }

    @Test
    fun getProfile_noConnection_returnsFailure() {
        server.shutdown()
        val result = api.getProfile("123")
        assertTrue(result is NetworkResult.Failure)
        assertTrue((result as NetworkResult.Failure).error is ApiError.NoConnection)
    }
}
