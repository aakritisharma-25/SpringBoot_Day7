package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employee")

public class EmployeeController {

    @Autowired
    EmployeeService service;


    // CREATE

    @PostMapping("/add")
    public String addEmployee(@Valid @RequestBody Employee emp) {
        return service.addEmployee(emp);
    }


    // DISPLAY

    @GetMapping("/all")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }


    // RAISE SALARY

    @PutMapping("/raise/{name}/{percent}")
    public String raiseSalary(@PathVariable String name,
                              @PathVariable int percent) {

        return service.raiseSalary(name, percent);
    }


    // DELETE

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.deleteEmployee(id);
    }

}