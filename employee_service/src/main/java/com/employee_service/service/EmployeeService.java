package com.employee_service.service;

import com.employee_service.dto.ResposneDto;
import org.springframework.stereotype.Service;
@Service
public interface EmployeeService {

    ResposneDto getEmployeeById(int id);
}
