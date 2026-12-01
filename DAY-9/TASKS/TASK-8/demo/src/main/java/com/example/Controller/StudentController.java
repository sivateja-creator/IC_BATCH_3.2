package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @GetMapping("/students")
    public String getAllStudents() {
        return "Displaying all students";
    }

    @GetMapping("/students/{id}")
    public String getStudent(@PathVariable int id) {
        return "Student ID: " + id;
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student) {
        return "Student Added Successfully: " + student.getName();
    }

    @PutMapping("/students/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student) {
        return "Student Updated Successfully. ID: " + id + ", Name: " + student.getName();
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student Deleted Successfully. ID: " + id;
    }
}