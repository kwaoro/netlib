package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест создания игры — POST со всеми полями и разбором созданной игры.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class CreateGameTest : TestBase() {

    @Test
    fun createGame_success() {
        server.enqueue(
            MockResponse().setResponseCode(200)
                .setBody("""{"id":"g1","name":"Вечерний бой","category":"Image","price":"100",
                    "status":"upcoming","start_time":"2026-12-20T18:00:00Z","end_time":"2026-12-20T20:00:00Z","host":null}""")
        )

        val result = api.createGame("Вечерний бой", "Image", "100", "2026-12-20T18:00:00Z", "2026-12-20T20:00:00Z")

        assertTrue(result is NetworkResult.Success)
        assertEquals("g1", (result as NetworkResult.Success).data.id)

        val recorded = server.takeRequest()
        assertEquals("/games", recorded.path)
        assertEquals("POST", recorded.method)
        val body = recorded.body.readUtf8()
        assertTrue(body.contains(""""name":"Вечерний бой""""))
        assertTrue(body.contains(""""start_time":"2026-12-20T18:00:00Z""""))
    }

    @Test
    fun createGame_validationError_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(400).setBody("bad request"))
        val result = api.createGame("", "Image", "100", "x", "y")
        assertTrue(result is NetworkResult.Failure)
        assertEquals(400, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
