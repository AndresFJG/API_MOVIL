package com.example.authandroid.data.repository

import com.example.authandroid.data.mapper.toDomain
import com.example.authandroid.data.remote.AuthApiService
import com.example.authandroid.data.remote.dto.LoginRequestDto
import com.example.authandroid.data.remote.dto.RegisterRequestDto
import com.example.authandroid.domain.model.User
import com.example.authandroid.domain.repository.AuthRepository
import retrofit2.HttpException
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApiService
) : AuthRepository {

    override suspend fun register(
        userName: String,
        email: String,
        password: String
    ): User {
        val request = RegisterRequestDto(
            userName = userName,
            email = email,
            password = password
        )

        val response = api.register(request)
        if (response.isSuccessful) {
            val userResponse = response.body()
                ?: throw IllegalStateException("Respuesta vacía del servidor")
            return userResponse.toDomain()
        } else {
            throw HttpException(response)
        }
    }

    override suspend fun login(
        email: String,
        password: String
    ): User {
        val request = LoginRequestDto(email = email, password = password)

        val response = api.login(request)
        if (response.isSuccessful) {
            val userResponse = response.body()
                ?: throw IllegalStateException("Respuesta vacía del servidor")
            return userResponse.toDomain()
        } else {
            throw HttpException(response)
        }
    }
}
