package com.example.demo.DAO;

import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Component;

import com.example.demo.Model.HotelEntity;
import com.example.demo.Repository.HotelRepository;

@Component
public class HotelDAO {
    private HotelRepository repository;

    public HotelDAO(HotelRepository repository) {
        this.repository = repository;
    }
public HotelEntity create(HotelEntity booking) {
    return repository.save(booking);
}

    public List<HotelEntity> getAll() {
        return repository.findAll();
    }

    public HotelEntity getById(int id) {
        return repository.findById(id).get();
    }

    public HotelEntity update(Integer id, HotelEntity bookings) {
        bookings.setId(id);
        return repository.save(bookings);
    }

    public void delete(int id) {
        repository.deleteById(id);

    }

    public List<HotelEntity> getByCustomer(String name) {
        return repository.findByCustomer(name);
    }

    public List<HotelEntity> getByStatus(String status) {
        return repository.findByStatus(status);
    }

    public List<HotelEntity> getByRoom(String roomNumber) {
        return repository.findByRoom(roomNumber);
    }
}
