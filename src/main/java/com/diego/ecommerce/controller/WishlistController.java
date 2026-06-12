package com.diego.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.diego.ecommerce.dto.Response.ResponseGlobalDTO;
import com.diego.ecommerce.dto.Response.WishlistResponseDTO;
import com.diego.ecommerce.service.WishlistService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/wishlist")
@RequiredArgsConstructor
public class WishlistController {
    
    private final WishlistService wishlistService;

    @GetMapping("/{userId}")
    public ResponseEntity<ResponseGlobalDTO<WishlistResponseDTO>> getWishlistByUser(@PathVariable Long userId){

        WishlistResponseDTO wishlist = wishlistService.getWishlistByUser(userId);

        ResponseGlobalDTO<WishlistResponseDTO> response = 
                ResponseGlobalDTO.<WishlistResponseDTO>builder()
                            .message("Esta es la lista de deseos del usuario")
                            .data(wishlist)
                            .build();

        return ResponseEntity.ok(response);
    }
}
