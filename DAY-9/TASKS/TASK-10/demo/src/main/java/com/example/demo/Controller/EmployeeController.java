package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public String getAllEmployees() {
        return "Displaying all employees";
    }

    @GetMapping("/employees/{id}")
    public String getEmployee(@PathVariable int id) {
        return "Employee ID: " + id;
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee) {
        return "Employee Added Successfully: " + employee.getName();
    }

    @PutMapping("/employees/{id}")
    public String updateSalary(@PathVariable int id, @RequestBody Employee employee) {
        return "Employee Salary Updated Successfully. Employee ID: " + id + ", New Salary: " + employee.getSalary();
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee Deleted Successfully. Employee ID: " + id;
    }
}