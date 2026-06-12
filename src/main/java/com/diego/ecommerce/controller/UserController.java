package com.diego.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.diego.ecommerce.dto.Request.UserRequestDTO;
import com.diego.ecommerce.dto.Response.ResponseGlobalDTO;
import com.diego.ecommerce.dto.Response.UserResponseDTO;
import com.diego.ecommerce.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Validated
public class UserController {
    
   public final UserService userService;

    @PostMapping
    public ResponseEntity<ResponseGlobalDTO<UserResponseDTO>> createdUser(@Valid @RequestBody UserRequestDTO request){

        UserResponseDTO response = userService.createdUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            ResponseGlobalDTO.<UserResponseDTO>builder()
                            .message("Usuario creado correctamente")
                            .data(response)
                            .build()
        );
    }

    @GetMapping
    public ResponseEntity<ResponseGlobalDTO<List<UserResponseDTO>>> listUser(){
        List<UserResponseDTO> user = userService.listUser();

        return ResponseEntity.ok(
            ResponseGlobalDTO.<List<UserResponseDTO>>builder()
                        .message("Lista de usuarios obtenia correctamente")
                        .data(user)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseGlobalDTO<UserResponseDTO>> showId(@Valid @PathVariable Long id,HttpServletRequest request){
        UserResponseDTO users = userService.showId(id);

        return ResponseEntity.ok(
            ResponseGlobalDTO.<UserResponseDTO>builder()
                        .message("Usuario encontrado.")
                        .data(users)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseGlobalDTO<UserResponseDTO>> deleteUserId(@PathVariable Long id){
        userService.deleteUserId(id);

        return ResponseEntity.ok(
            ResponseGlobalDTO.<UserResponseDTO>builder()
                        .message("Usuario eliminado correctamente")
                        .build()
        );
    }

}
