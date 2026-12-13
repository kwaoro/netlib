package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест сохранения результата — POST с телом won и time_spent_sec.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class SaveGameResultTest : TestBase() {

    @Test
    fun saveGameResult_success() {
        server.enqueue(MockResponse().setResponseCode(200))

        val result = api.saveGameResult("g1", won = true, timeSpentSec = 600)

        assertTrue(result is NetworkResult.Success)

        val recorded = server.takeRequest()
        assertEquals("/games/g1/result", recorded.path)
        assertEquals("POST", recorded.method)
        assertEquals("""{"won":true,"time_spent_sec":600}""", recorded.body.readUtf8())
    }

    @Test
    fun saveGameResult_serverError_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(400).setBody("bad result"))
        val result = api.saveGameResult("g1", won = false, timeSpentSec = -5)
        assertTrue(result is NetworkResult.Failure)
        assertEquals(400, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
