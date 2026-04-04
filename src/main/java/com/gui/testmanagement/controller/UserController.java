package com.gui.testmanagement.controller;

import com.gui.testmanagement.DTO.UserRequestDTO;
import com.gui.testmanagement.DTO.UserResponseDTO;
import com.gui.testmanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponseDTO createUser(@RequestBody @Valid UserRequestDTO userRequestDTO) {
        return userService.createUser(userRequestDTO);
    }

    @GetMapping("/{id}")
    public UserResponseDTO findUserById(@PathVariable Long id) {
        return userService.findUserById(id);
    }

    @GetMapping
    public List<UserResponseDTO> findAllUsers() {
        return userService.findAllUsers();
    }

    @PutMapping("/{id}")
    public UserResponseDTO updateUser(@RequestBody @Valid UserRequestDTO userRequestDTO, @PathVariable Long id) {
        return userService.updateUser(userRequestDTO, id);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

}
