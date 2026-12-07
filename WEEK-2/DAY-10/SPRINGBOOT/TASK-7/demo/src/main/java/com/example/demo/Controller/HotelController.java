package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import com.example.demo.Model.HotelEntity;
import com.example.demo.Service.HotelService;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")

public class HotelController {

    private HotelService service;

    public HotelController(HotelService service) {
        this.service = service;
    }

    @PostMapping("/bookings")
    public HotelEntity create(@RequestBody HotelEntity booking) {
        return service.create(booking);
    }

    @GetMapping("/bookings")
    public List<HotelEntity> getMethodName() {
        return service.getAll();
    }

    @GetMapping("/bookings/{id}")
    public HotelEntity getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PutMapping("/bookings/{id}")
    public HotelEntity update(@PathVariable Integer id, @RequestBody HotelEntity bookings) {
        return service.update(id, bookings);
    }

    @DeleteMapping("/bookings/{id}")
    public void deleteEntity(@PathVariable int id) {
        service.delete(id);
    }

    @GetMapping("/customer/{name}")
    public List<HotelEntity> getByCustomer(@PathVariable String name) {
        return service.getByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<HotelEntity> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/room/{roomNumber}")
    public List<HotelEntity> getByRoom(@PathVariable String roomNumber) {
        return service.getByRoom(roomNumber);
    }
}
