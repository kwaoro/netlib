package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест списка игр — массив в ответе разбирается в коллекцию.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class GetGamesTest : TestBase() {

    @Test
    fun getGames_success_parsesList() {
        server.enqueue(
            MockResponse().setResponseCode(200)
                .setBody("""[{"id":"g1","name":"Бой 1","category":"Image","price":"50",
                    "status":"upcoming","start_time":"t1","end_time":"t2","host":null},
                    {"id":"g2","name":"Бой 2","category":"Circle","price":"80",
                    "status":"finished","start_time":"t1","end_time":"t2","host":null}]""")
        )

        val result = api.getGames()

        assertTrue(result is NetworkResult.Success)
        val games = (result as NetworkResult.Success).data
        assertEquals(2, games.size)
        assertEquals("Бой 1", games[0].name)

        val recorded = server.takeRequest()
        assertEquals("/games", recorded.path)
        assertEquals("GET", recorded.method)
    }

    @Test
    fun getGames_serverError_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(500).setBody("error"))
        val result = api.getGames()
        assertTrue(result is NetworkResult.Failure)
        assertEquals(500, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
