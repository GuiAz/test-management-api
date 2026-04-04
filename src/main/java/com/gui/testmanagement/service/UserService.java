package com.gui.testmanagement.service;

import com.gui.testmanagement.DTO.UserRequestDTO;
import com.gui.testmanagement.DTO.UserResponseDTO;
import com.gui.testmanagement.model.User;
import com.gui.testmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        User user = new User(
                userRequestDTO.nome(),
                userRequestDTO.email(),
                userRequestDTO.password()
        );

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getNome(),
                savedUser.getEmail()
        );
    }

    public UserResponseDTO findUserById(Long id) {
        User savedUser = userRepository.findById(id).orElseThrow();
        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getNome(),
                savedUser.getEmail()
        );
    }

    public List<UserResponseDTO> findAllUsers() {
        List<User> savedUser = userRepository.findAll();

        List<UserResponseDTO> lista = savedUser.stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getNome(),
                        user.getEmail()
                ))
                .toList();
        return lista;
    }

    public UserResponseDTO updateUser(UserRequestDTO userRequestDTO, Long id) {
        User user = userRepository.findById(id).orElseThrow();

        user.setNome(userRequestDTO.nome());
        user.setEmail(userRequestDTO.email());
        user.setPassword(userRequestDTO.password());

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getNome(),
                savedUser.getEmail()
        );

    }

    public void deleteUser(Long id) {
        var usuarioEncontrado = userRepository.findById(id).orElseThrow();
        userRepository.delete(usuarioEncontrado);
    }

}
