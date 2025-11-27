package com.example.authandroid.domain.repository

import com.example.authandroid.domain.model.User

interface AuthRepository {

    suspend fun register(
        userName: String,
        email: String,
        password: String
    ): User

    suspend fun login(
        email: String,
        password: String
    ): User
}
