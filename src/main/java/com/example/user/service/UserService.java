package com.example.user.service;


import com.example.user.dto.UserDTO;
import com.example.user.model.User;
import com.example.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) { this.userRepository = userRepository; }

    public UserDTO saveUser(UserDTO userDTO) {
        User entity = User.builder()
                .nombre(userDTO.getNombre())
                .email(userDTO.getEmail())
                .telefono(userDTO.getTelefono())
                .build();

        User saved = userRepository.save(entity);

        UserDTO response = UserDTO.builder()
                .id(saved.getId())
                .nombre(saved.getNombre())
                .email(saved.getEmail())
                .telefono(saved.getTelefono())
                .build();

        return response;
    }

    public List<UserDTO> getAllUser(){
        List<User> userList = userRepository.findAll();
        return userList.stream().map(user -> UserDTO.builder()
                .id(user.getId())
                .nombre(user.getNombre())
                .email(user.getEmail())
                .telefono(user.getTelefono())
                .build()).collect(Collectors.toList());
    }



    public UserDTO getUserById (Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User no encontrado"));
        return UserDTO.builder()
                .id(user.getId())
                .nombre(user.getNombre())
                .email(user.getEmail())
                .telefono(user.getTelefono())
                .build();
    }

    public boolean deleteUser(long id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public UserDTO updateUser(long id, UserDTO userDTO){
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User no encontrado"));

        user.setNombre(userDTO.getNombre());
        user.setEmail(userDTO.getEmail());
        user.setTelefono(userDTO.getEmail());
        user.setEmail(userDTO.getEmail());

        User updated = userRepository.save(user);

        return UserDTO.builder()
                .id(updated.getId())
                .nombre(updated.getNombre())
                .email(updated.getEmail())
                .telefono(updated.getTelefono())
                .build();
    }
}
