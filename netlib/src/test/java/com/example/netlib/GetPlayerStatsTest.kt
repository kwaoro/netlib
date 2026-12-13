package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест статистики игрока — разбор числовых полей и карты по категориям.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class GetPlayerStatsTest : TestBase() {

    @Test
    fun getPlayerStats_success_parsesNumbers() {
        server.enqueue(
            MockResponse().setResponseCode(200)
                .setBody("""{"weekly_earnings":1500.0,"played_games":12,
                    "scheduled_games":3,"played_by_category":{"Image":7,"Circle":5}}""")
        )

        val result = api.getPlayerStats("1")

        assertTrue(result is NetworkResult.Success)
        val stats = (result as NetworkResult.Success).data
        assertEquals(12, stats.playedGames)
        assertEquals(1500.0, stats.weeklyEarnings, 0.001)
        assertEquals(7, stats.playedByCategory["Image"])

        val recorded = server.takeRequest()
        assertEquals("/users/1/stats", recorded.path)
        assertEquals("GET", recorded.method)
    }

    @Test
    fun getPlayerStats_serverError_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(500).setBody("error"))
        val result = api.getPlayerStats("1")
        assertTrue(result is NetworkResult.Failure)
        assertEquals(500, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
