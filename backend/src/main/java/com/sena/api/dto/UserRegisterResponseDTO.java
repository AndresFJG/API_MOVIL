package com.sena.api.dto;


public record UserRegisterResponseDTO(
        int idUser,
        String userName,
        String email
) {}
