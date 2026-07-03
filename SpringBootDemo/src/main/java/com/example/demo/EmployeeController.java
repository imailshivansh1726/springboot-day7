package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employee")
    public Employee getEmployee() {

        Employee employee = new Employee();

        employee.setId(101);
        employee.setName("Ayush");
        employee.setAge(22);
        employee.setSalary(50000);
        employee.setDesignation("Software Engineer");

        return employee;
    }
}