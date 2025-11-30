package com.tu.employeemanagementapp.mapper;

import com.tu.employeemanagementapp.dto.DepartmentRequestDTO;
import com.tu.employeemanagementapp.dto.DepartmentResponseDTO;
import com.tu.employeemanagementapp.model.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {EmployeeMapper.class})
public interface DepartmentMapper {

    DepartmentResponseDTO toDepartmentResponseDTO(Department department);

    List<DepartmentResponseDTO> toDepartmentResponseDTOList(List<Department> departments);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employees", ignore = true)
    Department toDepartment(DepartmentRequestDTO departmentRequestDTO);

}
