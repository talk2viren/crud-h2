package com.example.crudh2.controller;

import com.example.crudh2.entiry.Employee;
import com.example.crudh2.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("/api")
@Slf4j
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/test")
    public ResponseEntity<String> getTest(){
        return ResponseEntity.ok("test ok");
    }

    @GetMapping("/dept/")
    public ResponseEntity<List<Employee>> getApiKey(@RequestParam String dept){
        log.info("Dept >> ",dept);
        return ResponseEntity.ok(employeeService.searchByDepartment(dept));
    }
}
