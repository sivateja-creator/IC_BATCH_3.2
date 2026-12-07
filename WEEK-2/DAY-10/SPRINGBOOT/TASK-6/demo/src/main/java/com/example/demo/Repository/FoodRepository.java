package com.example.demo.Repository;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.FoodEntity;

public interface FoodRepository extends JpaRepository<FoodEntity, Integer> {

    List<FoodEntity> findByCustomerNameContainingIgnoreCase(String name);

    List<FoodEntity> findByOrderStatusIgnoreCase(String status);

    List<FoodEntity> findByOrderDate(LocalDate date);
}