package com.tu.employeemanagementapp.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DepartmentRequestDTO(
        @NotNull
        @Size(min = 2, max = 20, message = "Department name should be between 2 and 20 characters")
        String name
) {
    public DepartmentRequestDTO {
        if (name != null) name = name.trim();
    }
}
