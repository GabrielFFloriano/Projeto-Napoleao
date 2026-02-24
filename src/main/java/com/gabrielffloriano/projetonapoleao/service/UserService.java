package com.gabrielffloriano.projetonapoleao.service;

import com.gabrielffloriano.projetonapoleao.dto.UserRequestDTO;
import com.gabrielffloriano.projetonapoleao.dto.UserResponseDTO;
import com.gabrielffloriano.projetonapoleao.entity.UserEntity;
import com.gabrielffloriano.projetonapoleao.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<UserResponseDTO> findAll() {
        List<UserEntity> users = userRepository.findAll();
        return users.stream().map(UserResponseDTO::new).toList();
    }

    public Optional<UserResponseDTO> findById(Long id) {
        return Optional.of(new UserResponseDTO(Objects.requireNonNull(userRepository.findById(id).orElse(null))));
    }

    public UserResponseDTO save(UserRequestDTO userRequestDTO) {
        UserEntity user = new UserEntity(userRequestDTO.name(), userRequestDTO.login(), userRequestDTO.password());
        return new UserResponseDTO(userRepository.save(user));
    }

    public UserResponseDTO update(Long id, UserRequestDTO userRequestDTO) {
        UserEntity user = new UserEntity(id, userRequestDTO.name(), userRequestDTO.login(), userRequestDTO.password());
        return new UserResponseDTO(userRepository.save(user));
    }

    public void delete(Long id) {
        UserEntity user = userRepository.findById(id).orElse(null);
        userRepository.delete(Objects.requireNonNull(user));
    }
}
