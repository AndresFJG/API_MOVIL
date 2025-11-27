package com.example.authandroid.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RegisterRequestDto(
    @Json(name = "userName") val userName: String,
    @Json(name = "email") val email: String,
    @Json(name = "password") val password: String
)
