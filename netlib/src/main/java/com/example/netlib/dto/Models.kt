package com.example.netlib.dto

import com.google.gson.annotations.SerializedName

/**
 * Краткое описание: DTO-модели ответов сервера. Имена полей сверить со спецификацией API.
 * Дата создания: 14-12-2026
 * Автор создания: участник №X
 */
data class AuthResponseDto(
    @SerializedName("token") val token: String,
    @SerializedName("user") val user: UserDto
)

data class UserDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("avatar_url") val avatarUrl: String?
)

data class GameDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("category") val category: String,   // Image / Circle
    @SerializedName("price") val price: String,
    @SerializedName("status") val status: String,        // upcoming / finished
    @SerializedName("start_time") val startTime: String,
    @SerializedName("end_time") val endTime: String,
    @SerializedName("host") val host: UserDto?
)

data class GameInfoDto(
    @SerializedName("game") val game: GameDto,
    @SerializedName("players") val players: List<UserDto>,
    @SerializedName("has_opponent") val hasOpponent: Boolean
)

data class PlayerStatsDto(
    @SerializedName("weekly_earnings") val weeklyEarnings: Double,
    @SerializedName("played_games") val playedGames: Int,
    @SerializedName("scheduled_games") val scheduledGames: Int,
    @SerializedName("played_by_category") val playedByCategory: Map<String, Int>
)
