package com.ushasree.employee_management_system.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ushasree.employee_management_system.Model.Employee;
import com.ushasree.employee_management_system.Service.EmployeeService;

@RestController
public class EmployeeController {
@GetMapping("/test")
public String test() {
    return "Controller Working";
}
    @Autowired
    private EmployeeService service;

    @PostMapping("/save")
    public Employee save(@RequestBody Employee employee) {
System.out.println("reached controler");
        return service.save(employee);

    }
    @GetMapping("/employee")
    public List<Employee> getEmployee(){
        return service.getEmployee();

    }
}