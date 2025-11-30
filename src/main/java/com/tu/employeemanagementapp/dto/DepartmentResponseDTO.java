package com.tu.employeemanagementapp.dto;

import java.util.List;

public record DepartmentResponseDTO(
        Long id,
        String name,
        List<EmployeeSummaryResponseDTO> employees
) {
}
