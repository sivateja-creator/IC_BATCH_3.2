package com.college.student.controller;

import com.college.student.model.Student;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();

    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{id}")
    public Object getStudent(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }

        return "Student not found";
    }

    @GetMapping("/department")
    public ArrayList<Student> getDepartment(@RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/search")
    public ArrayList<Student> searchStudent(@RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/filter")
    public ArrayList<Student> filterMarks(@RequestParam double minMarks) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() >= minMarks) {
                result.add(s);
            }
        }

        return result;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        students.add(student);
        return "Student added successfully";
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setStudentName(student.getStudentName());
                s.setAge(student.getAge());
                s.setGender(student.getGender());
                s.setDepartment(student.getDepartment());
                s.setEmail(student.getEmail());
                s.setMarks(student.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }
}