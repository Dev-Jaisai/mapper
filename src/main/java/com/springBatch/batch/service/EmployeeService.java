package com.springBatch.batch.service;

import com.springBatch.batch.dto.EmployeeDTO;
import com.springBatch.batch.entity.Employee;
import com.springBatch.batch.mapper.EmployeeMapper;
import com.springBatch.batch.repo.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    EmployeeMapper employeeMapper;

    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {

        /*Employee employee = new Employee();

        employee.setName(employeeDTO.getName());
        employee.setDepartment(employeeDTO.getDepartment());
        employee.setSalary(employeeDTO.getSalary());*/


        Employee entity = employeeMapper.toEntity(employeeDTO);

        Employee newSavedEmployee = employeeRepository.save(entity);

/*
        EmployeeDTO employeeDTO1 = new EmployeeDTO();

        employeeDTO1.setName(newSavedEmployee.getName());
        employeeDTO1.setSalary(newSavedEmployee.getSalary());

        employeeDTO1.setDepartment(newSavedEmployee.getDepartment());

        //boiler plate code for mapping entity to dto*/

        EmployeeDTO dto = employeeMapper.toDto(newSavedEmployee);
        return dto;
    }
}
