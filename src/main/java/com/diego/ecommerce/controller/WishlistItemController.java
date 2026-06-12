package com.diego.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.diego.ecommerce.dto.Request.WishlistItemRequestDTO;
import com.diego.ecommerce.dto.Response.ResponseGlobalDTO;
import com.diego.ecommerce.dto.Response.WishlistItemResponseDTO;
import com.diego.ecommerce.service.WishlistItemService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/wishlist/item")
@RequiredArgsConstructor
public class WishlistItemController {
    
    private final WishlistItemService wishlistItemService;

    /**
     * Agregar producto a la wishlist
     * 
     * @param userId
     * @param request
     * @return
     */
    @PostMapping("/{userId}")
    public ResponseEntity<ResponseGlobalDTO<WishlistItemResponseDTO>> addProductToWishlist(@Valid @PathVariable Long userId, @RequestBody WishlistItemRequestDTO request){

         WishlistItemResponseDTO response =
                wishlistItemService.addProductToWishlist(
                        userId,
                        request
                );

        ResponseGlobalDTO<WishlistItemResponseDTO> apiResponse =
                ResponseGlobalDTO.<WishlistItemResponseDTO>builder()
                        .message("Producto agregado a la wishlist correctamente")
                        .data(response)
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    /**
     * Actualizar cantidad deseada
     * 
     * @param itemId
     * @param quantity
     * @return
     */
    @PutMapping("/{itemId}")
    public ResponseEntity<ResponseGlobalDTO<WishlistItemResponseDTO>> updateDesiredQuantity(@PathVariable Long itemId,@RequestParam Integer quantity){

        WishlistItemResponseDTO response =
                wishlistItemService.updateDesiredQuantity(
                        itemId,
                        quantity
                );

        ResponseGlobalDTO<WishlistItemResponseDTO> apiResponse =
                ResponseGlobalDTO.<WishlistItemResponseDTO>builder()
                        .message("Cantidad actualizada correctamente")
                        .data(response)
                        .build();

        return ResponseEntity.ok(apiResponse);
    }

    /**
     * Eliminar producto de la lista de deseos
     * 
     * @param itemId
     * @return
     */
    @DeleteMapping("/{itemId}")
    public ResponseEntity<ResponseGlobalDTO<Void>> removeProductFromWishlist(@PathVariable Long itemId){

        wishlistItemService.removeProductFromWishlist(itemId);

        ResponseGlobalDTO<Void> response =
                ResponseGlobalDTO.<Void>builder()
                        .message("Producto eliminado de la wishlist")
                        .build();

        return ResponseEntity.ok(response);
    }

}
