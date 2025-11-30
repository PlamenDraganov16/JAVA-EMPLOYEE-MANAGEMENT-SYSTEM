package com.tu.employeemanagementapp.service;

import com.tu.employeemanagementapp.dto.EmployeeNameProjectionDTO;
import com.tu.employeemanagementapp.dto.EmployeeRequestDTO;
import com.tu.employeemanagementapp.exception.ResourceNotFoundException;
import com.tu.employeemanagementapp.mapper.EmployeeMapper;
import org.springframework.http.ResponseEntity;
import com.tu.employeemanagementapp.model.Department;
import com.tu.employeemanagementapp.model.Employee;
import com.tu.employeemanagementapp.repository.EmployeeRepository;
import com.tu.employeemanagementapp.repository.projection.EmployeeNameProjection;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentService departmentService;
    private final EmployeeMapper employeeMapper;
    private final CloudinaryService cloudinaryService;

    @Transactional // Executes everything in the method at once
    public Employee saveEmployee(EmployeeRequestDTO employeeRequestDTO) {
        String requestDepartment = employeeRequestDTO.departmentName();
        Employee employee = employeeMapper.toEmployee(employeeRequestDTO);

        if (requestDepartment != null) {
            Department department = departmentService.getDepartmentByNameOrCreate(requestDepartment);
            employee.setDepartment(department);
        }

        return employeeRepository.save(employee);
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Transactional
    public void deleteEmployeeById(Long id) {
        if (employeeRepository.existsById(id)) employeeRepository.deleteById(id);
        else throw new ResourceNotFoundException(Employee.class, id);
    }

    @Transactional
    public Employee patchEmployeeFirstName(Long id, String firstName) {
        Employee fetchedEmployee = getEmployeeOrThrow(id);
        fetchedEmployee.setFirstName(firstName);
        return employeeRepository.save(fetchedEmployee);
    }

    @Transactional
    public Employee putEmployee(Long id, EmployeeRequestDTO employeeRequestDTO) {
        Employee fetchedEmployee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(Employee.class, id));

        employeeMapper.updateEmployeeFromRequestDTO(fetchedEmployee, employeeRequestDTO);

        if (employeeRequestDTO.departmentName() != null) {
            Department department = departmentService.getDepartmentByNameOrCreate(employeeRequestDTO.departmentName());
            fetchedEmployee.setDepartment(department);
        }
        return employeeRepository.save(fetchedEmployee);
    }

    @Transactional
    public Employee assignEmployeeToDepartment(Long id, Long departmentId) {
        Employee employee = getEmployeeOrThrow(id);
        Department department = departmentService.getDepartmentIdOrThrow(departmentId);

        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }

    public Employee getEmployeeOrThrow(Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(Employee.class, id));
    }

    @Transactional
    public void deleteEmployeeDepartmentViaQuery(Long employeeId) {
        int rowsAffected = employeeRepository.removeDepartment(employeeId);
        if (rowsAffected == 0) throw new ResourceNotFoundException(Employee.class, employeeId);
    }

    public List<Employee> getEmployeesWithPhoneNumberStartingWith(String phoneNumberStartSequence) {
        return employeeRepository.findByPhoneNumberStartingWith(phoneNumberStartSequence);
    }

    public List<Employee> getEmployeesWithSameLastNameAndDepartment(String searchedLastName) {
        return employeeRepository.findEmployeesWithSameLastNameAndDepartment(searchedLastName);
    }

    public List<EmployeeNameProjection> getEmployeeNamesByLastName(String lastName) {
        return employeeRepository.findByLastName(lastName);
    }

    public List<EmployeeNameProjectionDTO> getEmployeeNamesByFirstName(String firstName) {
        return employeeRepository.findByFirstName(firstName);
    }

    public Employee setEmployeeAvatar(Long id, MultipartFile image) {
        Employee fetchedEmployee = getEmployeeOrThrow(id);
        String publicId = cloudinaryService.uploadImage(image);

        fetchedEmployee.setAvatarPublicId(publicId);
        return employeeRepository.save(fetchedEmployee);
    }

    @Transactional
    public Employee patchEmployeeAvatar(Long employeeId, MultipartFile avatarImage) {
        Employee fetchedEmployee = getEmployeeOrThrow(employeeId);
        String imagePublicId = cloudinaryService.uploadImage(avatarImage);
        fetchedEmployee.setAvatarPublicId(imagePublicId);
        return employeeRepository.save(fetchedEmployee);
    }

    @Transactional
    public void deleteEmployeeAvatar(Long employeeId) {
        Employee fetchedEmployee = getEmployeeOrThrow(employeeId);
        cloudinaryService.deleteImage(fetchedEmployee.getAvatarPublicId());
        fetchedEmployee.setAvatarPublicId(null);
        employeeRepository.save(fetchedEmployee);
    }
}
