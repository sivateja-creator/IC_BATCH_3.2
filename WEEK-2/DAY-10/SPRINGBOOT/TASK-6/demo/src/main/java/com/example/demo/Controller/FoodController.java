package com.example.demo.Controller;

import java.util.List;
import java.time.LocalDate;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.FoodEntity;
import com.example.demo.Service.FoodService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = { "http://localhost:5500", "http://127.0.0.1:5500" })
public class FoodController {

    private final FoodService service;

    public FoodController(FoodService service) {
        this.service = service;
    }

    @PostMapping
    public FoodEntity addFood(@RequestBody FoodEntity food) {
        return service.addFood(food);
    }

    @GetMapping
    public List<FoodEntity> getAllFoods() {
        return service.getAllFoods();
    }

    @GetMapping("/{id}")
    public Object getFoodById(@PathVariable int id) {

        FoodEntity food = service.getFoodById(id);

        if (food == null) {
            return "Order not found";
        }

        return food;
    }

    @PutMapping("/{id}")
    public Object updateFood(@PathVariable int id, @RequestBody FoodEntity food) {

        FoodEntity updated = service.updateFood(id, food);

        if (updated == null) {
            return "Order not found";
        }

        return updated;
    }

    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id) {
        return service.deleteFood(id);
    }

    @GetMapping("/customer/{name}")
    public List<FoodEntity> getByCustomer(@PathVariable String name) {
        return service.getByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<FoodEntity> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/date/{date}")
    public List<FoodEntity> getByDate(@PathVariable String date) {
        return service.getByDate(LocalDate.parse(date));
    }
}