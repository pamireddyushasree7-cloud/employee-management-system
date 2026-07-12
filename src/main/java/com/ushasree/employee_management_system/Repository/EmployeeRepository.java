package com.ushasree.employee_management_system.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ushasree.employee_management_system.Model.Employee;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {
   private  List<Employee> emp=new ArrayList<Employee>();
public Employee save(Employee employee){

emp.add(employee);
   
    return employee;

}
    //     @Autowired
// private Employee repository;
// Employee emp = new Employee(1, "Usha", 30000, "Development"

// );
 public List<Employee> getEmployee(){
        return emp;
 }
}
