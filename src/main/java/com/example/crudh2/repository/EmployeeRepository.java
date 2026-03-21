package com.example.crudh2.repository;

import com.example.crudh2.entiry.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
