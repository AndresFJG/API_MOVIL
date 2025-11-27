package com.example.authandroid.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class UserResponseDto(
    @Json(name = "idUser") val idUser: Int?,
    @Json(name = "userName") val userName: String,
    @Json(name = "email") val email: String
)
