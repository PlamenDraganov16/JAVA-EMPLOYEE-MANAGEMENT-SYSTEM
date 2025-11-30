package com.tu.employeemanagementapp.dto;

public record EmployeeResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String phoneNumber,
        Long departmentId,
        String avatarImage,
        String departmentName
) {
}
