package com.example.netlib

import okhttp3.mockwebserver.MockResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Краткое описание: тест информации об игре — вложенный JSON с игроками и флагом противника.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class GetGameInfoTest : TestBase() {

    @Test
    fun getGameInfo_success_parsesNested() {
        server.enqueue(
            MockResponse().setResponseCode(200)
                .setBody("""{"game":{"id":"g1","name":"Бой","category":"Image","price":"50",
                    "status":"upcoming","start_time":"t1","end_time":"t2","host":null},
                    "players":[{"id":"1","name":"Scott","email":"a@mail.com"}],
                    "has_opponent":false}""")
        )

        val result = api.getGameInfo("g1")

        assertTrue(result is NetworkResult.Success)
        val info = (result as NetworkResult.Success).data
        assertEquals("g1", info.game.id)
        assertEquals(1, info.players.size)
        assertEquals(false, info.hasOpponent)

        val recorded = server.takeRequest()
        assertEquals("/games/g1", recorded.path)
        assertEquals("GET", recorded.method)
    }

    @Test
    fun getGameInfo_notFound_returnsFailure() {
        server.enqueue(MockResponse().setResponseCode(404).setBody("no game"))
        val result = api.getGameInfo("nope")
        assertTrue(result is NetworkResult.Failure)
        assertEquals(404, ((result as NetworkResult.Failure).error as ApiError.Http).code)
    }
}
