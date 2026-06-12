package com.diego.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diego.ecommerce.entity.Products;

public interface ProductsRepository extends JpaRepository<Products, Long>{
    
    Boolean existsByName(String name);
}
