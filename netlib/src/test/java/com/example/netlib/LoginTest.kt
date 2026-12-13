package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест авторизации — успешный POST с телом запроса и разбором ответа.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class LoginTest : TestBase() {

    @Test
    fun login_success() {
        // Предусловие: сервер отвечает JSON с токеном и пользователем
        server.enqueue(
            MockResponse().setResponseCode(200)
                .setBody("""{"token":"abc123","user":{"id":"1","name":"Scott","email":"scott@mail.com"}}""")
        )

        val result = api.login("scott@mail.com", "qwerty")

        assertTrue(result is NetworkResult.Success)
        val data = (result as NetworkResult.Success).data
        assertEquals("abc123", data.token)
        assertEquals("Scott", data.user.name)

        val recorded = server.takeRequest()
        assertEquals("/auth/login", recorded.path)
        assertEquals("POST", recorded.method)
        assertEquals(
            """{"email":"scott@mail.com","password":"qwerty"}""",
            recorded.body.readUtf8()
        )
    }

    @Test
    fun login_wrongPassword_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(401).setBody("unauthorized"))
        val result = api.login("scott@mail.com", "wrong")
        assertTrue(result is NetworkResult.Failure)
        val error = (result as NetworkResult.Failure).error
        assertEquals(401, (error as ApiError.Http).code)
    }
}
