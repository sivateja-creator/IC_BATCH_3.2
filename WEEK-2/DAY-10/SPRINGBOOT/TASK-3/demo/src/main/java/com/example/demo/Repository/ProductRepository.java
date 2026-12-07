package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.ProductEntity;

@Repository 
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
    
}
