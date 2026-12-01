package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/GET")
public class StudentController {

    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable int id) {
        return "Student ID: " + id;
    }
}