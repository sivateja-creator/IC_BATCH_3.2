package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.StudentEntity;

@Service
public class StudentServices {

    private final StudentDAO dao;

    public StudentServices(StudentDAO dao) {
        this.dao = dao;
    }

    public StudentEntity addStudent(StudentEntity student) {
        return dao.saveStudent(student);
    }

    public List<StudentEntity> getAllstudents() {
        return dao.getAllStudents();
    }

    public StudentEntity getStudentsById(int id) {
        return dao.getStudentById(id);
    }

    public StudentEntity updateStudents(int id, StudentEntity student) {
        return dao.updateStudents(id, student);
    }

    public void deleteByID(int id) {
        dao.deleteByID(id);
    }

    public List<StudentEntity> getStudByDep(String department) {
        return dao.getStudByDep(department);
    }

    public List<StudentEntity> getStudentsByFee(String fee_status) {
        return dao.getStudentsByFee(fee_status);
    }
}