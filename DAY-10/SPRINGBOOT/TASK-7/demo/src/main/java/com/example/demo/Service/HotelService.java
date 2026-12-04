package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.HotelDAO;
import com.example.demo.Model.HotelEntity;

@Service
public class HotelService {
    private HotelDAO dao;

    public HotelService(HotelDAO dao) {
        this.dao = dao;
    }

    public HotelEntity create(HotelEntity booking) {
        return dao.create(booking);
    }



    public List<HotelEntity> getAll() {
        return dao.getAll();
    }

    public HotelEntity getById(int id) {
        return dao.getById(id);
    }

    public HotelEntity update(Integer id, HotelEntity bookings) {
        return dao.update(id, bookings);
    }

    public void delete(int id) {
        dao.delete(id);

    }

    public List<HotelEntity> getByCustomer(String name) {
        return dao.getByCustomer(name);
    }

    public List<HotelEntity> getByStatus(String status) {
        return dao.getByStatus(status);
    }

    public List<HotelEntity> getByRoom(String roomNumber) {
        return dao.getByRoom(roomNumber);
    }

}
