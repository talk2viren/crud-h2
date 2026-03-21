package com.example.crudh2.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @Value("${AIVEN_MYSQL_USER:viren_default}")
//    @Value("${PATH:PAT}")
    private String password;

    @GetMapping("/key")
    public String getApiKey(){
        System.out.println("System Env: " + System.getenv("AIVEN_MYSQL_PWD"));
        return password;
    }
}
