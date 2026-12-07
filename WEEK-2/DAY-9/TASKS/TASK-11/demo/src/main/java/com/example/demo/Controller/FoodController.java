package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodController {

    @GetMapping("/foods")
    public String getAllFoods() {
        return "Displaying all food items";
    }

    @GetMapping("/foods/{id}")
    public String getFoodById(@PathVariable int id) {
        return "Food ID: " + id;
    }

    @GetMapping("/foods/category")
    public String getFoodByCategory(@RequestParam String category) {
        return "Food Category: " + category;
    }

    @PostMapping("/foods")
    public String addFood(@RequestBody Food food) {
        return "Food Added Successfully: " + food.getName();
    }

    @PutMapping("/foods/{id}")
    public String updateFood(@PathVariable int id, @RequestBody Food food) {
        return "Food Updated Successfully. ID: " + id + ", Name: " + food.getName() + ", Price: " + food.getPrice();
    }

    @DeleteMapping("/foods/{id}")
    public String deleteFood(@PathVariable int id) {
        return "Food Deleted Successfully. ID: " + id;
    }
}