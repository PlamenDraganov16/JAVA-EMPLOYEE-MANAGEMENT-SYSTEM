package com.tu.employeemanagementapp.service;

import com.tu.employeemanagementapp.dto.DepartmentRequestDTO;
import com.tu.employeemanagementapp.exception.ResourceNotFoundException;
import com.tu.employeemanagementapp.mapper.DepartmentMapper;
import com.tu.employeemanagementapp.model.Department;
import com.tu.employeemanagementapp.model.Employee;
import com.tu.employeemanagementapp.repository.DepartmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional()
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Transactional
    public Department saveDepartment(DepartmentRequestDTO departmentRequestDTO) {
        Department department = departmentMapper.toDepartment(departmentRequestDTO);
        department.setName(department.getName());
        return departmentRepository.save(department);
    }

    @Transactional
    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    public List<Department> getDepartments() {
        return departmentRepository.findAll();
    }

    public void deleteDepartment(Long id) {

        if (departmentRepository.existsById(id)) {
            departmentRepository.deleteById(id);
        } else {
            throw new ResourceNotFoundException(Department.class, id);
        }
    }

    public Optional<Department> getDepartmentByName(String name) {
        return departmentRepository.findByName(name);
    }

    public Department getDepartmentIdOrThrow(Long id) {
        return departmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(Department.class, id));
    }

    public Department getDepartmentByNameOrCreate(String name) {
        Optional<Department> fetchedDepartment = departmentRepository.findByName(name);
        return fetchedDepartment.orElseGet(() -> departmentRepository.save(new Department(name)));
    }


}
