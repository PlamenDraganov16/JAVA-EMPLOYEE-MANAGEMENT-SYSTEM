package com.tu.employeemanagementapp.controller;

import com.tu.employeemanagementapp.dto.EmployeeNameProjectionDTO;
import com.tu.employeemanagementapp.dto.EmployeeNameResponseDTO;
import com.tu.employeemanagementapp.dto.EmployeeRequestDTO;
import com.tu.employeemanagementapp.dto.EmployeeResponseDTO;
import com.tu.employeemanagementapp.mapper.EmployeeMapper;
import com.tu.employeemanagementapp.model.Employee;
import com.tu.employeemanagementapp.repository.projection.EmployeeNameProjection;
import com.tu.employeemanagementapp.service.EmployeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
@Validated
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    @PostMapping()
    public ResponseEntity<EmployeeResponseDTO> saveEmployee(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {
        Employee savedEmployee = employeeService.saveEmployee(employeeRequestDTO);
        return new ResponseEntity<>(employeeMapper.toEmployeeResponseDTO(savedEmployee), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable @Positive Long id) {
        Employee fetchedEmployee = employeeService.getEmployeeOrThrow(id);
        return ResponseEntity.ok(employeeMapper.toEmployeeResponseDTO(fetchedEmployee));
    }

    @GetMapping()
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
        return new ResponseEntity<>(employeeMapper.toEmployeeResponseDTOList(employeeService.getAllEmployees()), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable @Positive Long id) {
        try {
            employeeService.deleteEmployeeById(id);
            return ResponseEntity.noContent().build();
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/{id}/firstName")
    public ResponseEntity<EmployeeResponseDTO> patchEmployeeFirstName(@PathVariable @Positive Long id,
                                                                      @RequestParam @NotBlank @Size(min = 2, max = 20) String newFirstName) {
        Employee patchedEmployee = employeeService.patchEmployeeFirstName(id, newFirstName);
        return ResponseEntity.ok(employeeMapper.toEmployeeResponseDTO(patchedEmployee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> putEmployee(@PathVariable @Positive Long id,
                                                           @RequestBody @Valid EmployeeRequestDTO employeeRequestDTO) {
        try {
            Employee editedEmployee = employeeService.putEmployee(id, employeeRequestDTO);
            return new ResponseEntity<>(employeeMapper.toEmployeeResponseDTO(editedEmployee), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @PutMapping("/{employeeId}/department/{departmentId}")
    public ResponseEntity<EmployeeResponseDTO> assignEmployeeDepartment(@PathVariable @Positive Long employeeId,
                                                                        @PathVariable @Positive Long departmentId) {
        try {
            Employee employee = employeeService.assignEmployeeToDepartment(employeeId, departmentId);
            return new ResponseEntity<>(employeeMapper.toEmployeeResponseDTO(employee), HttpStatus.OK);
        } catch (EmptyResultDataAccessException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{employeeId}/departmentViaQuery")
    public ResponseEntity<Void> deleteEmployeeDepartmentViaQuery(@PathVariable @Positive Long employeeId) {
        employeeService.deleteEmployeeDepartmentViaQuery(employeeId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/filter/byPhoneNumberStartSequence")
    public ResponseEntity<List<Employee>> getEmployeesByPhoneNumberSequence(@RequestParam String phoneNumberStartSequence) {
        return new ResponseEntity<>(employeeService.getEmployeesWithPhoneNumberStartingWith(phoneNumberStartSequence), HttpStatus.OK);
    }

    @GetMapping("/filter/bySameLastNameAndDepartment")
    public ResponseEntity<List<Employee>> getEmployeesWithSameLastNameAndDepartment(@RequestParam String lastName) {
        return new ResponseEntity<>(employeeService.getEmployeesWithSameLastNameAndDepartment(lastName), HttpStatus.OK);
    }

    @GetMapping("/filter/lastName")
    public ResponseEntity<List<EmployeeNameResponseDTO>> getEmployeesByLastName(@RequestParam @NotBlank String lastName) {
        List<EmployeeNameProjection> employeeNameProjections = employeeService.getEmployeeNamesByLastName(lastName);
        return new ResponseEntity<>(employeeMapper.toEmployeeNameResponseDTOList(employeeNameProjections), HttpStatus.OK);
    }

    @GetMapping("/filter/firstName")
    public ResponseEntity<List<EmployeeNameResponseDTO>> getEmployeesByFirstName(@RequestParam @NotBlank String firstName) {
        List<EmployeeNameProjectionDTO> employeeNameProjectionDTOs = employeeService.getEmployeeNamesByFirstName(firstName);
        return new ResponseEntity<>(employeeMapper.toEmployeeNameResponseDTOListFromProjectionDTOList(employeeNameProjectionDTOs), HttpStatus.OK);
    }

    @PatchMapping(value = "/{id}/avatar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmployeeResponseDTO> patchEmployeeAvatar(@PathVariable @Positive Long id,
                                                                   @RequestParam MultipartFile file) {
        Employee patchedEmployee = employeeService.patchEmployeeAvatar(id, file);
        return ResponseEntity.ok(employeeMapper.toEmployeeResponseDTO(patchedEmployee));
    }

    @DeleteMapping("/{id}/avatar")
    public ResponseEntity<Void> deleteEmployeeAvatar(@PathVariable @Positive Long id) {
        employeeService.deleteEmployeeAvatar(id);
        return ResponseEntity.ok().build();
    }
}
