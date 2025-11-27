package com.example.authandroid.data.mapper

import com.example.authandroid.data.remote.dto.UserResponseDto
import com.example.authandroid.domain.model.User

fun UserResponseDto.toDomain(): User =
    User(
        idUser = idUser,
        userName = userName,
        email = email
    )
