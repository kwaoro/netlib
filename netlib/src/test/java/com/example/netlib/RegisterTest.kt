package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест регистрации — успешный POST с телом и обработкой ошибки занятого email.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class RegisterTest : TestBase() {

    @Test
    fun register_success() {
        server.enqueue(
            MockResponse().setResponseCode(200)
                .setBody("""{"token":"tok1","user":{"id":"7","name":"Ann","email":"ann@mail.com"}}""")
        )

        val result = api.register("Ann", "ann@mail.com", "pass")

        assertTrue(result is NetworkResult.Success)
        assertEquals("Ann", (result as NetworkResult.Success).data.user.name)

        val recorded = server.takeRequest()
        assertEquals("/auth/register", recorded.path)
        assertEquals(
            """{"name":"Ann","email":"ann@mail.com","password":"pass"}""",
            recorded.body.readUtf8()
        )
    }

    @Test
    fun register_emailTaken_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(409).setBody("email exists"))
        val result = api.register("Ann", "ann@mail.com", "pass")
        assertTrue(result is NetworkResult.Failure)
        assertEquals(409, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
