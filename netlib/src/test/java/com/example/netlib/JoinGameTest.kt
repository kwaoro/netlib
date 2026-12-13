package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест подключения к игре — пустой ответ превращается в Success, путь содержит id.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class JoinGameTest : TestBase() {

    @Test
    fun joinGame_success() {
        server.enqueue(MockResponse().setResponseCode(200))

        val result = api.joinGame("g1")

        assertTrue(result is NetworkResult.Success)

        val recorded = server.takeRequest()
        assertEquals("/games/g1/join", recorded.path)
        assertEquals("POST", recorded.method)
    }

    @Test
    fun joinGame_gameFull_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(409).setBody("already full"))
        val result = api.joinGame("g1")
        assertTrue(result is NetworkResult.Failure)
        assertEquals(409, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
