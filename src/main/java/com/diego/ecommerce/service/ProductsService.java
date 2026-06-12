package com.diego.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.diego.ecommerce.dto.Request.ProductsRequestDTO;
import com.diego.ecommerce.dto.Response.DeletedResponseDTO;
import com.diego.ecommerce.dto.Response.ProductsResponseDTO;
import com.diego.ecommerce.entity.Products;
import com.diego.ecommerce.repository.ProductsRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor
public class ProductsService {
    
    public final ProductsRepository productsRepository;

    public ProductsResponseDTO createdProduct(ProductsRequestDTO request){

        if (productsRepository.existsByName(request.getName())) {
            throw new RuntimeException("El nombre ya existe.");
        }

        Products products = new Products();
        products.setName(request.getName());
        products.setDescription(request.getDescription());
        products.setPrice(request.getPrice());
        products.setStock(request.getStock());

        Products saveProduct = productsRepository.save(products);

        return toResponse(saveProduct);
    }

    public List<ProductsResponseDTO> listProduct(){
        return productsRepository.findAll().stream().map(this :: toResponse).toList();
    }

    public ProductsResponseDTO showId(Long id){
        Products products = productsRepository.findById(id).orElseThrow(()-> new RuntimeException("Producto no encontrado"));

        return toResponse(products);
    }

    public ProductsResponseDTO updateId(Long id, ProductsRequestDTO request){
        Products products = productsRepository.findById(id).orElseThrow(()-> new RuntimeException("Producto no encontrado"));

        products.setName(request.getName());
        products.setDescription(request.getDescription());
        products.setPrice(request.getPrice());
        products.setStock(request.getStock());

        Products saveProduct = productsRepository.save(products);

        return toResponse(saveProduct);
    }

    public DeletedResponseDTO deletedProducId(Long id){
        productsRepository.findById(id).orElseThrow(()-> new RuntimeException("Producto no encontrado"));
        productsRepository.deleteById(id);

        return DeletedResponseDTO.builder()
                .message("Usuario eliminado correctamente")
                .build();
    }










    public ProductsResponseDTO toResponse(Products products){
        return ProductsResponseDTO.builder()
                .id(products.getId())
                .name(products.getName())
                .description(products.getDescription())
                .price(products.getPrice())
                .stock(products.getStock())
                .active(products.getActive())
                .createdAt(products.getCreatedAt())
                .updatedAt(products.getUpdatedAt())
                .build();
    }
}
