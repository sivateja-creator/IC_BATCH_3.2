package com.example.demo.DAO;

import java.util.List;
import java.time.LocalDate;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.FoodEntity;
import com.example.demo.Repository.FoodRepository;

@Repository
public class FoodDAO {

    private final FoodRepository repository;

    public FoodDAO(FoodRepository repository) {
        this.repository = repository;
    }

    public FoodEntity addFood(FoodEntity food) {
        return repository.save(food);
    }

    public List<FoodEntity> getAllFoods() {
        return repository.findAll();
    }

    public FoodEntity getFoodById(int id) {
        return repository.findById(id).orElse(null);
    }

    public FoodEntity updateFood(int id, FoodEntity food) {

        FoodEntity old = repository.findById(id).orElse(null);

        if (old == null) {
            return null;
        }

        old.setCustomerName(food.getCustomerName());
        old.setPhoneNumber(food.getPhoneNumber());
        old.setFoodName(food.getFoodName());
        old.setQuantity(food.getQuantity());
        old.setPrice(food.getPrice());
        old.setTotalAmount(food.getTotalAmount());
        old.setOrderStatus(food.getOrderStatus());
        old.setOrderDate(food.getOrderDate());

        return repository.save(old);
    }

    public String deleteFood(int id) {

        if (!repository.existsById(id)) {
            return "Order not found";
        }

        repository.deleteById(id);

        return "Order deleted successfully";
    }

    public List<FoodEntity> getByCustomer(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<FoodEntity> getByStatus(String status) {
        return repository.findByOrderStatusIgnoreCase(status);
    }

    public List<FoodEntity> getByDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }
}