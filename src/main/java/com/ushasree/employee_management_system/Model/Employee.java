package com.ushasree.employee_management_system.Model;

public class Employee {

    private int employeeId;
    private String employeeName;
    private int employeeSalary;
    private String employeeDept;

    // No-Argument Constructor (Required by Spring/Jackson)
    public Employee() {
    }

    // Parameterized Constructor
    public Employee(int employeeId, String employeeName, int employeeSalary, String employeeDept) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
        this.employeeDept = employeeDept;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(int employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public String getEmployeeDept() {
        return employeeDept;
    }

    public void setEmployeeDept(String employeeDept) {
        this.employeeDept = employeeDept;
    }
}