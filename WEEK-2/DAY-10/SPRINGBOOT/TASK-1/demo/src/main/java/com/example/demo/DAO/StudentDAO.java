package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    // Add Student
    public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
    }

    // Display All Students
    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    // Search Student By ID
    public StudentEntity getStudentById(int id) {
        return repository.findById(id).orElseThrow();
    }

    // Update Student
    public StudentEntity updateStudents(int id, StudentEntity student) {

        StudentEntity oldData = repository.findById(id).orElseThrow();

        oldData.setStudentName(student.getStudentName());
        oldData.setEmail(student.getEmail());
        oldData.setPhoneNumber(student.getPhoneNumber());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmissionDate(student.getAdmissionDate());
        oldData.setFeeStatus(student.getFeeStatus());

        return repository.save(oldData);
    }

    // Delete Student
    public void deleteByID(int id) {
        repository.deleteById(id);
    }

    // Search By Department
    public List<StudentEntity> getStudByDep(String department) {
        return repository.findByDepartment(department);
    }

    // Search By Fee Status
    public List<StudentEntity> getStudentsByFee(String feeStatus) {
        return repository.findByFeeStatus(feeStatus);
    }
}