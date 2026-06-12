package com.diego.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.diego.ecommerce.dto.Response.WishlistItemResponseDTO;
import com.diego.ecommerce.dto.Response.WishlistResponseDTO;
import com.diego.ecommerce.entity.Wishlist;
import com.diego.ecommerce.entity.WishlistItem;
import com.diego.ecommerce.repository.WishlistRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {
    
    private final WishlistRepository wishlistRepository;

    @Override
    public WishlistResponseDTO getWishlistByUser(Long userId){
        Wishlist wishlist = wishlistRepository.findByUserId(userId).orElseThrow(()-> new RuntimeException("Lista de deseos no encontrada"));

        List<WishlistItemResponseDTO> items = wishlist.getItems().stream().map(this :: toItemResponse).toList();

        return WishlistResponseDTO.builder()
                        .id(wishlist.getId())
                        .userId(wishlist.getUser().getId())
                        .items(items)
                        .createdAt(wishlist.getCreatedAt())
                        .build();
    }


    private WishlistItemResponseDTO toItemResponse(WishlistItem item){

        boolean available = item.getProducts().getStock() > 0;

        return WishlistItemResponseDTO.builder()
                        .id(item.getId())
                        .productId(item.getProducts().getId())
                        .productName(item.getProducts().getName())
                        .productDescription(item.getProducts().getDescription())
                        .productPrice(item.getProducts().getPrice())
                        .stock(item.getProducts().getStock())
                        .available(available)
                        .desiredQuantity(item.getDesiredQuantity())
                        .addedAt(item.getAddedAt())
                        .build();
    }

}
