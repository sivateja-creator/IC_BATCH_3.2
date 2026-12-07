package com.example.demo.Service;

import java.util.List;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.FoodDAO;
import com.example.demo.Model.FoodEntity;

@Service
public class FoodService {

    private final FoodDAO dao;

    public FoodService(FoodDAO dao) {
        this.dao = dao;
    }

    public FoodEntity addFood(FoodEntity food) {

        if (food.getQuantity() <= 0 || food.getPrice() <= 0) {
            throw new IllegalArgumentException("Quantity and price must be greater than zero");
        }

        food.setTotalAmount(food.getQuantity() * food.getPrice());

        if (food.getOrderStatus() == null) {
            food.setOrderStatus("PENDING");
        }

        return dao.addFood(food);
    }

    public List<FoodEntity> getAllFoods() {
        return dao.getAllFoods();
    }

    public FoodEntity getFoodById(int id) {
        return dao.getFoodById(id);
    }

    public FoodEntity updateFood(int id, FoodEntity food) {

        if (food.getQuantity() <= 0 || food.getPrice() <= 0) {
            throw new IllegalArgumentException("Quantity and price must be greater than zero");
        }

        food.setTotalAmount(food.getQuantity() * food.getPrice());

        return dao.updateFood(id, food);
    }

    public String deleteFood(int id) {
        return dao.deleteFood(id);
    }

    public List<FoodEntity> getByCustomer(String name) {
        return dao.getByCustomer(name);
    }

    public List<FoodEntity> getByStatus(String status) {
        return dao.getByStatus(status);
    }

    public List<FoodEntity> getByDate(LocalDate date) {
        return dao.getByDate(date);
    }
}