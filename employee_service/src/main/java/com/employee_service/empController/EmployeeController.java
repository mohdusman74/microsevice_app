package com.employee_service.empController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class EmployeeController {
    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/employee")
    ResponseEntity<String> getEmplyeeName(){

       String address= restTemplate.getForObject("http://localhost:8081/address", String.class);
        System.out.println(address);
        return ResponseEntity.ok("my name usman"+ address);
    }
}
