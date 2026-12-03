package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Service.StudentService;

@CrossOrigin(origins = "*")
@RestController
public class StudentController {

    public final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public String name() {
        return "Hello world";
    }

    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    @GetMapping("/getstud")
    public List<StudentEntity> getAllStud() {
        return service.getAllStud();
    }

    @GetMapping("/getid/{id}")
    public StudentEntity getStudByid(@PathVariable int id) {
        return service.getStudByid(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deletestud(@PathVariable int id) {
        try {
            service.delstudbyid(id);
            return "Student deleted successfully";
        } catch (Exception e) {
            return "Student not found";
        }
    }

    @PutMapping("update/{id}")
    public StudentEntity upStud(@PathVariable int id, @RequestBody StudentEntity student) {
        return service.updateStud(id, student);
    }
}