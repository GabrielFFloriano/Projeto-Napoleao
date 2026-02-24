package com.gabrielffloriano.projetonapoleao.dto;

import com.gabrielffloriano.projetonapoleao.entity.UserEntity;

public record UserResponseDTO(Long id, String name, String login) {

    public UserResponseDTO(UserEntity entity) {
        this(entity.getId(),entity.getName(), entity.getLogin());
    }
}
