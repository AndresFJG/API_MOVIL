package com.sena.api.dto;


public record UserRegisterRequestDTO(
        String userName,
        String email,
        String password
) {}
