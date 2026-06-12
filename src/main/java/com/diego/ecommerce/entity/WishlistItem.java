package com.diego.ecommerce.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "wishlist_items")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WishlistItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Muchas filaS  WishList_items
     * pertenecen a una wishlist una lista de deseos
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wishlist_id", nullable = false)
    private Wishlist wishlist;

    /**
     * Muchas wishlist_item 
     * pueden apuntar al mismo producto
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Products products;

    // cantidad deseada del producto en la lista de deseos
    @Builder.Default
    @Column(name = "desired_quantity", nullable = false)
    private Integer desiredQuantity = 1;

    // fecha y hora en que se agregó el producto a la lista de deseos
    @Column(name = "added_at", updatable = false)
    private LocalDateTime addedAt;


}
