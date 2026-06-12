package com.diego.ecommerce.service;

import com.diego.ecommerce.dto.Request.WishlistItemRequestDTO;
import com.diego.ecommerce.dto.Response.WishlistItemResponseDTO;

public interface WishlistItemService {
    
    /**
     * Agrega un producto a la lista de deseos de un usuario específico.
     * Si el producto ya existe en la lista de deseos, se actualiza la cantidad deseada.
     * @param userId
     * @param request
     * @return
     */
    WishlistItemResponseDTO addProductToWishlist(
        Long userId,
        WishlistItemRequestDTO request);
        

    /**
     * Actualiza la cantidad deseada de un producto específico en la lista de deseos.
     * @param itemId
     * @param quantity
     * @return
     */
    WishlistItemResponseDTO updateDesiredQuantity(
        Long itemId,
        Integer quantity
    );

    /**
     * Elimina un producto de la lista de deseos.
     * @param itemId
     */
    void removeProductFromWishlist(Long itemId);

}
