package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест изменения профиля — PUT с телом и путём, содержащим id пользователя.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class UpdateProfileTest : TestBase() {

    @Test
    fun updateProfile_success() {
        server.enqueue(
            MockResponse().setResponseCode(200)
                .setBody("""{"id":"5","name":"NewName","email":"scott@mail.com","avatar_url":"http://x/img.png"}""")
        )

        val result = api.updateProfile("5", "NewName", "http://x/img.png")

        assertTrue(result is NetworkResult.Success)
        assertEquals("NewName", (result as NetworkResult.Success).data.name)

        val recorded = server.takeRequest()
        assertEquals("/users/5", recorded.path)
        assertEquals("PUT", recorded.method)
        assertEquals(
            """{"name":"NewName","avatar_url":"http://x/img.png"}""",
            recorded.body.readUtf8()
        )
    }

    @Test
    fun updateProfile_notFound_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(404).setBody("no user"))
        val result = api.updateProfile("999", "Name", null)
        assertTrue(result is NetworkResult.Failure)
        assertEquals(404, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
