package com.sena.api.dto;

public record UserLoginRequestDTO(
        String email,
        String password
) {
}
