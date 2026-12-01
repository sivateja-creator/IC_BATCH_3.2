package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @GetMapping("/college")
    public String college() {
        return "Mother Theresa Institute of Engineering and Technology";
    }

    @GetMapping("/department")
    public String department() {
        return "AI&DS";
    }

    @GetMapping("/about")
    public String course() {
        return "Java Full stack";
    }
}