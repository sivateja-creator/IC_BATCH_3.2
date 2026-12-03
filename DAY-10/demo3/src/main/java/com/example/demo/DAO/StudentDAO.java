package com.example.demo.DAO;

import org.springframework.stereotype.Component;
import com.example.demo.Repository.StudentRepository;
import com.example.demo.Model.StudentEntity;
import java.util.List;  
@Component 
public class StudentDAO {
    private final StudentRepository repository;
    public  StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }
//insert a new row into table
public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
    }
//reading all students from the table
    public List<StudentEntity> getAllStudentEntity() {
        return repository.findAll();   
}
//Reading data by ID
public StudentEntity getStudentById(int id) {
        return repository.findById(id).get();
}
//delete by id
public void deleteStudent(int id) {
        repository.deleteById(id);
}
//update by id
public StudentEntity updateStudent(int id, StudentEntity student) {
        StudentEntity oldData = repository.findById(id).orElseThrow();
            oldData.setName(student.getName());
            oldData.setDepartment(student.getDepartment());
            oldData.setAge(student.getAge());
           return repository.save(oldData);
    }
}
