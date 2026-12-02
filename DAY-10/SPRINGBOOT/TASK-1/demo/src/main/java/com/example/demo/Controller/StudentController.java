package com.example.demo.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/api")
public class StudentController{
@PostMapping("/students")
public String addstu(@RequestBody String entity) {
    return entity;
}
@GetMapping("/students")
public String getstu(@RequestParam String param) {
    return new String();
}
@GetMapping("/students/{id}")
public String getstudid(@RequestParam id)
return id;
}
