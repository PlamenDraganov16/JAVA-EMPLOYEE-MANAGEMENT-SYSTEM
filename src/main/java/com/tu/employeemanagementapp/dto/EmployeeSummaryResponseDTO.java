package com.tu.employeemanagementapp.dto;

public record EmployeeSummaryResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String phoneNumber
) {
}
