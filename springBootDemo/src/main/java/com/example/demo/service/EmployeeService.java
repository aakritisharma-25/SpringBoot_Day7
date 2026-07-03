package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.EmployeeNotFoundException;
import com.example.demo.model.Employee;
import com.example.demo.repo.EmployeeRepo;

@Service

public class EmployeeService {

    @Autowired
    EmployeeRepo repo;

    
    // ADD EMPLOYEE

    public String addEmployee(Employee emp) {

        if (emp.getDesignation().equals("PROG")) {
            emp.setSalary(25000);
        }

        else if (emp.getDesignation().equals("MANG")) {
            emp.setSalary(30000);
        }

        else if (emp.getDesignation().equals("TEST")) {
            emp.setSalary(20000);
        }

        else {
            throw new RuntimeException("Invalid Designation");
        }

        repo.save(emp);

        return "Employee added successfully";
    }


    // DISPLAY ALL

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }


    // RAISE SALARY

    public String raiseSalary(String name, int percent) {

        Employee emp = repo.findByName(name);

        if (emp == null) {
            throw new EmployeeNotFoundException("Employee not found");
        }

        if (percent < 1 || percent > 10) {
            return "Percentage should be between 1 to 10";
        }

        double newSalary = emp.getSalary() +
                (emp.getSalary() * percent / 100);

        emp.setSalary(newSalary);

        repo.save(emp);

        return "Salary updated successfully";
    }


    // DELETE EMPLOYEE

    public String deleteEmployee(int id) {

        if (!repo.existsById(id)) {
            throw new EmployeeNotFoundException("Employee not found");
        }

        repo.deleteById(id);

        return "Employee deleted successfully";
    }

}