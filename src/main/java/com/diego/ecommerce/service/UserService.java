package com.diego.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.diego.ecommerce.dto.Request.UserRequestDTO;
import com.diego.ecommerce.dto.Response.DeletedResponseDTO;
import com.diego.ecommerce.dto.Response.UserResponseDTO;
import com.diego.ecommerce.entity.User;
import com.diego.ecommerce.enums.Rol;
import com.diego.ecommerce.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    
    public final UserRepository userRepository;

    public UserResponseDTO createdUser(UserRequestDTO request){

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo ya existe, Ingresa otro correo");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        if (request.getRole() != null) {
            user.setRole(request.getRole());
        }else {
            user.setRole(Rol.CUSTOMER);
        }

        User userSave = userRepository.save(user);

        return toResponse(userSave);
    }

    public List<UserResponseDTO> listUser(){
        return userRepository.findAll().stream().map(this :: toResponse).toList();
    }


    public UserResponseDTO showId(Long id){
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        return toResponse(user);
    }

    public DeletedResponseDTO deleteUserId(Long id){
        userRepository.findById(id).orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        userRepository.deleteById(id);

        return DeletedResponseDTO.builder()
                    .message("Usuario eliminado correctamente")
                    .build();
    }



    public UserResponseDTO toResponse(User user){
        return UserResponseDTO.builder()
                    .id(user.getId())
                    .name(user.getName())
                    .email(user.getEmail())
                    .password(user.getPassword())
                    .role(user.getRole().name())
                    .enabled(user.getEnabled())
                    .createdAt(user.getCreatedAt())
                    .build();
    }
}
