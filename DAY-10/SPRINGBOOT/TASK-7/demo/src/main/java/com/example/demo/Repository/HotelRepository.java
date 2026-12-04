package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Model.HotelEntity;

public interface HotelRepository extends JpaRepository<HotelEntity, Integer> {

    @Query("SELECT h FROM HotelEntity h WHERE h.customerName = :name")
    List<HotelEntity> findByCustomer(@Param("name") String name);

    @Query("SELECT h FROM HotelEntity h WHERE h.bookingStatus = :status")
    List<HotelEntity> findByStatus(@Param("status") String status);

    @Query("SELECT h FROM HotelEntity h WHERE h.roomNumber = :roomNumber")
    List<HotelEntity> findByRoom(@Param("roomNumber") String roomNumber);
}