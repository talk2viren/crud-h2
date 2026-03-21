package com.example.crudh2.service;

import com.example.crudh2.entiry.Employee;
import com.example.crudh2.repository.EmployeeRepository;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> searchByDepartment(String dept){
        return employeeRepository.findAll();
    }
}
