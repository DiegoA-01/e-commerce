package com.diego.ecommerce.service;

import org.springframework.stereotype.Service;

import com.diego.ecommerce.dto.Request.WishlistItemRequestDTO;
import com.diego.ecommerce.dto.Response.WishlistItemResponseDTO;
import com.diego.ecommerce.entity.Products;
import com.diego.ecommerce.entity.Wishlist;
import com.diego.ecommerce.entity.WishlistItem;
import com.diego.ecommerce.repository.ProductsRepository;
import com.diego.ecommerce.repository.WishlistItemRepository;
import com.diego.ecommerce.repository.WishlistRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WishlistItemServiceImpl implements WishlistItemService{
    
    private final WishlistRepository wishlistRepository;
    private final WishlistItemRepository wishlistItemRepository;
    private final ProductsRepository productsRepository;

    @Override
    public WishlistItemResponseDTO addProductToWishlist(Long userId, WishlistItemRequestDTO request){

        Wishlist wishlist = wishlistRepository.findByUserId(userId).orElseThrow(()-> new RuntimeException("Lista de deseo no encontrada."));

        Products products = productsRepository.findById(request.getProductId()).orElseThrow(()-> new RuntimeException("Producto no encontrado."));

        wishlistItemRepository.findByWishlistIdAndProductId(wishlist.getId(), products.getId()).ifPresent(item ->{ 
            throw new RuntimeException("El producto ya esta en las lista de deseo");
        });

        WishlistItem item = WishlistItem.builder()
                .wishlist(wishlist)
                .products(products)
                .desiredQuantity(request.getDesiredQuantity())
                .build();

        WishlistItem saveItem = wishlistItemRepository.save(item);

        return toResponse(saveItem);
     }

     @Override
     public WishlistItemResponseDTO updateDesiredQuantity(Long itemId, Integer quantity){

        WishlistItem item = wishlistItemRepository.findById(itemId).orElseThrow(()-> new RuntimeException("Item no encontrado"));

        item.setDesiredQuantity(quantity);

        WishlistItem updateItem = wishlistItemRepository.save(item);

        return toResponse(updateItem);
     }

     @Override
     public void removeProductFromWishlist(Long itemId){

        WishlistItem item = wishlistItemRepository.findById(itemId).orElseThrow(()-> new RuntimeException("Item no encontrado."));

        wishlistItemRepository.delete(item);

     }

    private WishlistItemResponseDTO toResponse(WishlistItem item){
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
