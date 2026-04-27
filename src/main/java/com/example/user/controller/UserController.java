package com.example.user.controller;


import com.example.user.dto.UserDTO;
import com.example.user.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    @PostMapping("//user")
    public UserDTO saveUser(@RequestBody UserDTO user) { return userService.saveUser(user);}

    @GetMapping("/user")
    public List<UserDTO> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/user/{id}")
    public UserDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id) ? "User eliminado correctamente" : "Error al eliminar el usuario";
    }

    @PutMapping("/user/{id}")
    public UserDTO updateUser(@PathVariable Long id, @RequestBody UserDTO user) {
        return userService.updateUser(id, user);
    }

}