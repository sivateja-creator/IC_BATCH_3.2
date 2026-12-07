package com.example.demo.Controller ;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController 

public class StudentController {
    
@GetMapping("/hello")
    public String calling(){
        return "Hello World";
    }
}