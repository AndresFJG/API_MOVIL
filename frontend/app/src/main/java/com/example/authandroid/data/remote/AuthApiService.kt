package com.example.authandroid.data.remote

import com.example.authandroid.data.remote.dto.LoginRequestDto
import com.example.authandroid.data.remote.dto.RegisterRequestDto
import com.example.authandroid.data.remote.dto.UserResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST("api/users/register")
    suspend fun register(
        @Body request: RegisterRequestDto
    ): Response<UserResponseDto>

    @POST("api/users/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<UserResponseDto>
}
