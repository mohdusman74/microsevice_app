package com.employee_service.service;

import com.employee_service.dto.EmployeeDto;
import com.employee_service.dto.ResposneDto;
import com.employee_service.entity.EmployeeDetails;
import com.employee_service.repository.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmplyeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public ResposneDto getEmployeeById(int id) {
        Optional<EmployeeDetails> employee = employeeRepo.findById(id);
        if (employee.isPresent()) {
            EmployeeDto employeeDto = modelMapper.map(employee, EmployeeDto.class);
//                    new EmployeeDto(employee.get().getEmail(), employee.get().getName(), employee.get().getBloodGroup());
            return ResposneDto.getResponse(employeeDto, "SUCCESS");
        } else {
            return ResposneDto.getResponse("No Records Found.", "SUCCESS");
        }
    }
}
