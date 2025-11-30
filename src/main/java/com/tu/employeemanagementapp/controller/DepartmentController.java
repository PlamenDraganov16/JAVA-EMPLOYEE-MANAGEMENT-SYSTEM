package com.tu.employeemanagementapp.controller;

import com.tu.employeemanagementapp.dto.DepartmentRequestDTO;
import com.tu.employeemanagementapp.dto.DepartmentResponseDTO;
import com.tu.employeemanagementapp.mapper.DepartmentMapper;
import com.tu.employeemanagementapp.model.Department;
import com.tu.employeemanagementapp.service.DepartmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;
    private final DepartmentMapper departmentMapper;

    @PostMapping()
    public ResponseEntity<DepartmentResponseDTO> saveDepartment(@Valid @RequestBody DepartmentRequestDTO departmentRequestDTO) {
        Department savedDepartment = departmentService.saveDepartment(departmentRequestDTO);
        return new ResponseEntity<>(departmentMapper.toDepartmentResponseDTO(savedDepartment), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDTO> getDepartmentById(@PathVariable @Positive Long id) {
        Department fetchedDepartment = departmentService.getDepartmentIdOrThrow(id);
        return ResponseEntity.ok(departmentMapper.toDepartmentResponseDTO(fetchedDepartment));
    }

    @GetMapping()
    public ResponseEntity<List<DepartmentResponseDTO>> getAllDepartments() {
        return new ResponseEntity<>(departmentMapper.toDepartmentResponseDTOList(departmentService.getDepartments()), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable @Positive Long id) {
        departmentService.deleteDepartment(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
