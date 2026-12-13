package com.example.netlib

import android.util.Log
import com.example.netlib.dto.*
import com.google.gson.Gson

/**
 * Краткое описание: фасад сетевого слоя. Выполняет 11 запросов к серверу из задания,
 * приводит ответы к единому NetworkResult через ErrorHandler и ResponseParser.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
class ApiClient(private val http: HttpClient) {

    private val gson = Gson()

    @Suppress("UNCHECKED_CAST")
    private fun <T> call(path: String, type: Class<T>?, request: () -> ApiResponse): NetworkResult<T> =
        try {
            val response = request()
            if (response.code in 200..299) {
                if (response.body.isBlank() || type == null) {
                    NetworkResult.Success(null as T)
                } else {
                    NetworkResult.Success(gson.fromJson(response.body, type))
                }
            } else {
                Log.e("[ApiClient]", "Ошибка — код ${response.code}: ${response.body}")
                NetworkResult.Failure(ErrorHandler.map(response.code, response.body))
            }
        } catch (e: ApiError) {
            NetworkResult.Failure(e)
        } catch (e: Exception) {
            NetworkResult.Failure(ErrorHandler.map(e))
        }

    private fun callEmpty(path: String, request: () -> ApiResponse): NetworkResult<Unit> =
        try {
            val response = request()
            if (response.code in 200..299) {
                NetworkResult.Success(Unit)
            } else {
                Log.e("[ApiClient]", "Ошибка — код ${response.code}: ${response.body}")
                NetworkResult.Failure(ErrorHandler.map(response.code, response.body))
            }
        } catch (e: ApiError) {
            NetworkResult.Failure(e)
        } catch (e: Exception) {
            NetworkResult.Failure(ErrorHandler.map(e))
        }
    // 1. Авторизация
    fun login(email: String, password: String) =
        call(Endpoints.LOGIN, AuthResponseDto::class.java) {
            http.post(Endpoints.LOGIN, gson.toJson(mapOf("email" to email, "password" to password)))
        }

    // 2. Регистрация
    fun register(name: String, email: String, password: String) =
        call(Endpoints.REGISTER, AuthResponseDto::class.java) {
            http.post(Endpoints.REGISTER, gson.toJson(mapOf("name" to name, "email" to email, "password" to password)))
        }

    // 3. Изменение профиля
    fun updateProfile(userId: String, name: String, avatarUrl: String?) =
        call(Endpoints.profile(userId), UserDto::class.java) {
            http.put(Endpoints.profile(userId), gson.toJson(mapOf("name" to name, "avatar_url" to avatarUrl)))
        }

    // 4. Информация о профиле
    fun getProfile(userId: String) =
        call(Endpoints.profile(userId), UserDto::class.java) { http.get(Endpoints.profile(userId)) }

    // 5. Выход
    fun logout(): NetworkResult<Unit> =
        callEmpty(Endpoints.LOGOUT) { http.post(Endpoints.LOGOUT, null) }

    // 6. Создание игры
    fun createGame(name: String, category: String, price: String, startTime: String, endTime: String) =
        call(Endpoints.GAMES, GameDto::class.java) {
            http.post(Endpoints.GAMES, gson.toJson(mapOf(
                "name" to name, "category" to category, "price" to price,
                "start_time" to startTime, "end_time" to endTime)))
        }

    // 7. Список игр
    fun getGames() =
        call(Endpoints.GAMES, Array<GameDto>::class.java) { http.get(Endpoints.GAMES) }

    // 8. Информация об игре
    fun getGameInfo(id: String) =
        call(Endpoints.gameInfo(id), GameInfoDto::class.java) { http.get(Endpoints.gameInfo(id)) }

    // 9. Подключение к игре
    fun joinGame(id: String): NetworkResult<Unit> =
        callEmpty(Endpoints.gameJoin(id)) { http.post(Endpoints.gameJoin(id), null) }

    // 10. Статистика игрока
    fun getPlayerStats(userId: String) =
        call(Endpoints.stats(userId), PlayerStatsDto::class.java) { http.get(Endpoints.stats(userId)) }

    // 11. Сохранение результата игры
    fun saveGameResult(id: String, won: Boolean, timeSpentSec: Int): NetworkResult<Unit> =
        callEmpty(Endpoints.gameResult(id)) {
            http.post(Endpoints.gameResult(id), gson.toJson(mapOf("won" to won, "time_spent_sec" to timeSpentSec)))
        }
}
