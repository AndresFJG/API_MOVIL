package com.sena.api.services;

import com.sena.api.dto.UserLoginResponseDTO;
import com.sena.api.dto.UserRegisterRequestDTO;
import com.sena.api.dto.UserRegisterResponseDTO;
import com.sena.api.entity.UserEntity;
import com.sena.api.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public UserRegisterResponseDTO createUser(UserRegisterRequestDTO request) {
        UserEntity user = new UserEntity();
        user.setUserName(request.userName());
        user.setEmail(request.email());
        user.setPassword(request.password());

        UserEntity saved = userRepository.save(user);
        return new UserRegisterResponseDTO(saved.getIdUser(),
                saved.getUserName(),saved.getEmail());
    }

    // Login
    public UserLoginResponseDTO login(String email, String password) {
        UserEntity user = userRepository.findByEmail(email);

        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }

        if (!user.getPassword().equals(password)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Contraseña incorrecta");
        }

        return new UserLoginResponseDTO(user.getEmail());
    }
}
