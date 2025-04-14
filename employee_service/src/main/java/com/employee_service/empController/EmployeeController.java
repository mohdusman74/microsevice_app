package com.employee_service.empController;

import com.employee_service.dto.ResposneDto;
import com.employee_service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class EmployeeController {
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/employee")
    ResponseEntity<String> getEmplyeeName() {

        String address = restTemplate.getForObject("http://localhost:8081/address", String.class);
        System.out.println(address);
        return ResponseEntity.ok("my name usman" + address);
    }

    @GetMapping("/employee/{id}")
    ResponseEntity<ResposneDto> getEmplyeeBiId(@PathVariable("id") int id) {
        ResposneDto resposneDto = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(resposneDto);
    }
}
