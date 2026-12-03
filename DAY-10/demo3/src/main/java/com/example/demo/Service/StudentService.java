package com.example.demo.Service;
import org.springframework.stereotype.Service;
import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.StudentEntity;
import java.util.List;
@Service 
public class StudentService {
    private final StudentDAO dao;
    public StudentService(StudentDAO dao) {
        this.dao=dao;
}
public StudentEntity addStudent(StudentEntity student)
{
    return dao.saveStudent(student);
}
public List<StudentEntity> getAllStud() {
    return dao.getAllStudentEntity(); 
}
public StudentEntity getStudByid(int id) {
    return dao.getStudentById(id);
}
public void  delstudbyid(int id) {
    dao.deleteStudent(id);
}
public StudentEntity updateStud(int id, StudentEntity student){
    return dao.updateStudent(id, student);
}
}