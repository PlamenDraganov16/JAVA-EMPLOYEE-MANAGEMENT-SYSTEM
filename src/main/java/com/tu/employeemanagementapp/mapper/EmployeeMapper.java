package com.tu.employeemanagementapp.mapper;

import com.tu.employeemanagementapp.dto.*;
import com.tu.employeemanagementapp.model.Employee;
import com.tu.employeemanagementapp.repository.projection.EmployeeNameProjection;
import com.tu.employeemanagementapp.service.CloudinaryService;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class EmployeeMapper {

    @Autowired
    protected CloudinaryService cloudinaryService;

    @Mapping(target = "departmentId", source = "department.id")
    @Mapping(target = "departmentName", source = "department.name")
    @Mapping(target = "avatarImage",
            source = "avatarPublicId",
            qualifiedByName = "avatarUrl")
    public abstract EmployeeResponseDTO toEmployeeResponseDTO(Employee employee);

    public abstract List<EmployeeResponseDTO> toEmployeeResponseDTOList(List<Employee> employees);

    @Named("avatarUrl")
    public String generateAvatarUrl(String avatarPublicId) {
        if(avatarPublicId == null || avatarPublicId.isBlank()) return null;
        return cloudinaryService.generateUrl(avatarPublicId, 200, 200);
    }

    public abstract EmployeeSummaryResponseDTO toEmployeeSummaryResponseDTO(Employee employee);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    public abstract Employee toEmployee(EmployeeRequestDTO employeeRequestDTO);

    public abstract List<EmployeeNameResponseDTO> toEmployeeNameResponseDTOList(List<EmployeeNameProjection> employeeNameProjections);

    public abstract List<EmployeeNameResponseDTO> toEmployeeNameResponseDTOListFromProjectionDTOList(List<EmployeeNameProjectionDTO> employeeNameProjectionDTOs);

    @Mapping(target = "department", ignore = true)
    public abstract void updateEmployeeFromRequestDTO(@MappingTarget Employee employee, EmployeeRequestDTO employeeRequestDTO);

    /*
    @AfterMapping
    protected void trimEmployeeFields(@MappingTarget Employee employee, EmployeeRequestDTO employeeRequestDTO) {
        employee.setFirstName(employeeRequestDTO.firstName().trim());
        employee.setLastName(employeeRequestDTO.lastName().trim());
        if (employee.getPhoneNumber() != null) {
            employee.setPhoneNumber(employee.getPhoneNumber().trim());
        }
    }
    */

}
