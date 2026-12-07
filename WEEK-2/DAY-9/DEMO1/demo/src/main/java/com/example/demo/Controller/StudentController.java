package com.example.demo.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController 
@RequestMapping("/api")
public class StudentController {
    @PutMapping("/students")
    public String AddStudent()
    {

      return "shiva";
    }
    @PostMapping("/leapyear/{year}")
    public int leapyear(@PathVariable int year)
    {
        return year;
    }
    @GetMapping ("/students")
    public String getStudent()
    {
        return "shiva";
    }
}
