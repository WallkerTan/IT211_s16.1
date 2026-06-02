package org.example.session16_b1.controller;

import org.example.session16_b1.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @GetMapping
    public List<Employee> getAllEmployees() {
        return Arrays.asList(
                new Employee(1L, "Nguyen Van A", 5000.0),
                new Employee(2L, "Nguyen Van B", 5000.0),
                new Employee(3L, "Nguyen Van C", 3000.0)
        );
    }
}
