package com.gabrielffloriano.projetonapoleao.dto;

import com.gabrielffloriano.projetonapoleao.entity.UserEntity;

public record UserRequestDTO(String name, String login, String password) {

    public UserRequestDTO(UserEntity entity) {
        this(entity.getName(), entity.getLogin(), entity.getPassword());
    }
}
