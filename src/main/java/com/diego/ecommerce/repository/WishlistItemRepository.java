package com.diego.ecommerce.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diego.ecommerce.entity.WishlistItem;

public interface WishlistItemRepository extends JpaRepository<WishlistItem, Long> {
    
    //Trae todos los productos de una lista de deseos específica
    List<WishlistItem> findByWishlistId(Long wishlistId);

    // Método para encontrar un elemento específico en la lista de deseos por el ID de la lista de deseos y el ID del producto
    Optional<WishlistItem> findByWishlistIdAndProductId(
            Long wishlistId, 
            Long productId
    );
}
