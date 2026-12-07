package com.example.demo.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable ;
@RestController 
@RequestMapping("/teacher")
public class TeacherController {
    @PutMapping("/hello")
    public String lohith()
    {
        return "MG";
    }
    @PostMapping("/leapyear/{year}")
    public int leapyear(@PathVariable int year)
    {
        return year;
    }
}
