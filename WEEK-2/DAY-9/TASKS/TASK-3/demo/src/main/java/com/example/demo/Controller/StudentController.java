package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController 
@RequestMapping("/student")

public class StudentController {
    @GetMapping("/student")
    public String details(){
        return " siva age is 20";
    }
    
    @GetMapping("/name")
    public String Name(){
        return "siva";
    }
    @GetMapping("/department")
    public String dpt(){
        return "AI&DS";
    }
}
