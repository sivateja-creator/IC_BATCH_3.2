package com.example.demo.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Model.EmployeeEntity;
@Service 
public class EmployeeService {
    private EmployeeDAO DAO;
    public EmployeeService(EmployeeDAO dAO) {
        DAO = dAO;
    }
    public EmployeeEntity saveEmployee(EmployeeEntity employee)
    {
        return DAO.save(employee);
    }
    public List<EmployeeEntity> getAllEmployees(int id){
        return DAO.findAll();
    }
    public EmployeeEntity getById(int id){
        return DAO.findById(id).orElseThrow();
    }
public EmployeeEntity updateEmployee(int id,EmployeeEntity employee){
EmployeeEntity oldData=DAO.findById(id).orElseThrow();
oldData.setEmployee_name(employee.getEmployee_name());
oldData.setEmail(employee.getEmail());
oldData.setPhone_number(employee.getPhone_number());
oldData.setDesignation(employee.getDesignation());
oldData.setDepartment(employee.getDepartment());
oldData.setSalary(employee.getSalary());
oldData.setJoining_date(employee.getJoining_date());
oldData.setEmployment_status(employee.getEmployment_status());
return DAO.save(employee);
    }
    public void deleteid(int id){
        DAO.deleteById(id);
    }
    public List<EmployeeEntity> getbyDepartment(String department)
    {
        return DAO.findByDepartment(department);
    }
    public List<EmployeeEntity> getbyDesignation(String designation){
        return DAO.findByDesignation(designation);
    }
    public List<EmployeeEntity> getBysalary(double salary){
        return DAO.findBysalary(salary);
    }

}

   
    
    

