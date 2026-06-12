package com.diego.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diego.ecommerce.entity.Wishlist;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    
    // Método para encontrar la lista de deseos por el ID del usuario asociado a la lista de deseos
    Optional<Wishlist> findByUserId(Long userId);
}
