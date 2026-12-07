package com.example.demo.DAO;
import java.util.List;
import org.springframework.stereotype.Component;
import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Repository.EmployeeRepository;
@Component 
public class EmployeeDAO {
    public EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }
    public EmployeeEntity saveEmployee(EmployeeEntity employee)
    {
        return repository.save(employee);
    }
    public List<EmployeeEntity> getAllEmployees(int id){
        return repository.findAll();
    }
    public EmployeeEntity getById(int id){
        return repository.findById(id).orElseThrow();
    }
public EmployeeEntity updateEmployee(int id,EmployeeEntity employee){
EmployeeEntity oldData=repository.findById(id).orElseThrow();
oldData.setEmployee_name(employee.getEmployee_name());
oldData.setEmail(employee.getEmail());
oldData.setPhone_number(employee.getPhone_number());
oldData.setDesignation(employee.getDesignation());
oldData.setDepartment(employee.getDepartment());
oldData.setSalary(employee.getSalary());
oldData.setJoining_date(employee.getJoining_date());
oldData.setEmployment_status(employee.getEmployment_status());
return repository.save(employee);
    }
    public void deleteid(int id){
        repository.deleteById(id);
    }
    public List<EmployeeEntity> getbyDepartment(String department)
    {
        return repository.findByDepartment(department);
    }
    public List<EmployeeEntity> getbyDesignation(String designation){
        return repository.findByDesignation(designation);
    }
    public List<EmployeeEntity> getBysalary(double salary){
        return repository.findBysalary(salary);
    }

    public Object findById(int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public List<EmployeeEntity> findAll() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public EmployeeEntity save(EmployeeEntity employee) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
