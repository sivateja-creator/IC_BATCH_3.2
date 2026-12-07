package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.EmployeeEntity;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {

    public List<EmployeeEntity> findByDepartment(String department);

    public List<EmployeeEntity> findByDesignation(String designation);

    public List<EmployeeEntity> findBysalary(double salary);

}
