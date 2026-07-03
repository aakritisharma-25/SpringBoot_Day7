package com.example.demo.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Employee {

    @Id
    private int id;

    @Pattern(
    	    regexp = "^[A-Za-z]+( [A-Za-z]+){1,3}$",
    	    message = "Name should contain only letters and 1 to 3 spaces only"
    	)
    	private String name;
   

    @Min(value = 18, message = "Age should be minimum 18")
    @Max(value = 60, message = "Age should be maximum 60")
    private int age;

    private String designation;

    private double salary;
}