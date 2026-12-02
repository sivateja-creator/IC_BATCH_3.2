package com.example.demo.DAO;
import java.util.List;
import com.example.demo.Model.StudentEntity;
public interface  StudentDAO {
StudentEntity addStudent(StudentEntity studentEntity);
List<StudentEntity> getAllstudents();
StudentEntity getStudentById(int id);
}