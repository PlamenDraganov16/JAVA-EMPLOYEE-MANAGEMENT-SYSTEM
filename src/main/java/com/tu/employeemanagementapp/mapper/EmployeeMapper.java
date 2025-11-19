package com.tu.employeemanagementapp.mapper;

import com.tu.employeemanagementapp.dto.*;
import com.tu.employeemanagementapp.model.Employee;
import com.tu.employeemanagementapp.repository.projection.EmployeeNameProjection;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EmployeeMapper {

    @Mapping(target = "departmentId", source = "department.id")
    @Mapping(target = "departmentName", source = "department.name")
    EmployeeResponseDTO toEmployeeResponseDTO(Employee employee);

    List<EmployeeResponseDTO> toEmployeeResponseDTOList(List<Employee> employees);

    EmployeeSummaryResponseDTO toEmployeeSummaryResponseDTO(Employee employee);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    Employee toEmployee(EmployeeRequestDTO employeeRequestDTO);

    List<EmployeeNameResponseDTO> toEmployeeNameResponseDTOList(List<EmployeeNameProjection> employeeNameProjections);

    List<EmployeeNameResponseDTO> toEmployeeNameResponseDTOListFromProjectionDTOList(List<EmployeeNameProjectionDTO> employeeNameProjectionDTOs);

    @Mapping(target = "department", ignore = true)
    void updateEmployeeFromRequestDTO(@MappingTarget Employee employee, EmployeeRequestDTO employeeRequestDTO);

    @AfterMapping
    default void trimEmployeeFields(@MappingTarget Employee employee, EmployeeRequestDTO employeeRequestDTO) {
        employee.setFirstName(employeeRequestDTO.firstName().trim());
        employee.setLastName(employeeRequestDTO.lastName().trim());
        if (employee.getPhoneNumber() != null) {
            employee.setPhoneNumber(employee.getPhoneNumber().trim());
        }
    }
}
