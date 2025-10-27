package com.springBatch.batch.mapper;

import com.springBatch.batch.dto.EmployeeDTO;
import com.springBatch.batch.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;


@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    @Mapping(source = "name",target ="fname" )
    @Mapping(source = "dep",target ="department" )

    EmployeeDTO toDto(Employee employee);


    @Mapping(source = "fname",target ="name" )
    @Mapping(source = "department",target ="dep" )

    Employee toEntity(EmployeeDTO employeeDTO);

}
