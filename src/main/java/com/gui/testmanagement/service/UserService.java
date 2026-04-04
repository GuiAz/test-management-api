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

    public UserResponseDTO create(UserRequestDTO userRequestDTO) {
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

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<User> findAllUser(User users) {
        return userRepository.findAll();
    }

    public User updateUser(User user, Long id) {
        var usuarioEncontrado = userRepository.findById(id).orElseThrow();
        usuarioEncontrado.setNome(user.getNome());
        usuarioEncontrado.setEmail(user.getEmail());
        usuarioEncontrado.setPassword(user.getPassword());

        return userRepository.save(usuarioEncontrado);
    }

    public void deleteUser(Long id) {
        var usuarioEncontrado = userRepository.findById(id).orElseThrow();
        userRepository.delete(usuarioEncontrado);
    }

}
