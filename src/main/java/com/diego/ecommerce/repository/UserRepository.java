package com.diego.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diego.ecommerce.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
    Boolean existsByEmail(String email);
}
