package com.diego.ecommerce.service;

import com.diego.ecommerce.dto.Response.WishlistResponseDTO;

public interface WishlistService {
    
    WishlistResponseDTO getWishlistByUser(Long userId);
}
