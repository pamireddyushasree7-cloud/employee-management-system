package com.ushasree.employee_management_system.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ushasree.employee_management_system.Model.Employee;
import com.ushasree.employee_management_system.Repository.EmployeeRepository;

@Service
public class EmployeeService {
    @Autowired
private EmployeeRepository repository;
public Employee save(Employee employee){


if(employee.getEmployeeName()==null){
    throw new RuntimeException("Employee name canot be empty");
}
if(employee.getEmployeeSalary()<30000){
   employee.setEmployeeSalary( employee.getEmployeeSalary()+5000);
}
else{
    employee.setEmployeeSalary(employee.getEmployeeSalary()+2000);
}

return repository.save(employee);
}
 public List<Employee> getEmployee(){
        return repository.getEmployee();
 }
}