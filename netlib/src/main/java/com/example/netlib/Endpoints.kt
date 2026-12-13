package com.example.netlib

/**
 * Краткое описание: перечисление всех эндпоинтов сервера в одном месте (DRY).
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
object Endpoints {
    const val LOGIN = "auth/login"
    const val REGISTER = "auth/register"
    const val LOGOUT = "auth/logout"
    const val PROFILE = "users/{id}"           // GET инфо о профиле, PUT изменение
    const val GAMES = "games"                  // GET список, POST создание
    const val GAME_INFO = "games/{id}"         // GET информация об игре
    const val GAME_JOIN = "games/{id}/join"    // POST подключение к игре
    const val GAME_RESULT = "games/{id}/result"// POST сохранение результата
    const val STATS = "users/{id}/stats"       // GET статистика игрока

    fun profile(userId: String) = PROFILE.replace("{id}", userId)
    fun gameInfo(id: String) = GAME_INFO.replace("{id}", id)
    fun gameJoin(id: String) = GAME_JOIN.replace("{id}", id)
    fun gameResult(id: String) = GAME_RESULT.replace("{id}", id)
    fun stats(userId: String) = STATS.replace("{id}", userId)
}
