package com.example.demo.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
 @RestController 
public class WelcomeController {
    @GetMapping("/welcome")
    public String Welcome()
    {
        return "Welcome to Spring Boot Development";
    }
    @GetMapping("/about")
    public String About(){
        return "My name is Padibandla Sivateja. I am a B.Tech 3rd-year student in AI&DS at MTIEAT";
    }
}
