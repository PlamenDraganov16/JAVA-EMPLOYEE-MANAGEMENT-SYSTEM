package com.tu.employeemanagementapp.startup;

import com.tu.employeemanagementapp.model.Employee;
import com.tu.employeemanagementapp.repository.DepartmentRepository;
import com.tu.employeemanagementapp.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@Order(2)
@RequiredArgsConstructor
public class EmployeeSeeder implements CommandLineRunner {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public void run(String... args) throws Exception {

        Employee employee1 = Employee.builder()
                .firstName("Milen")
                .lastName("Milenov")
                .phoneNumber("0888888888")
                .department(departmentRepository.findById(2L).orElseThrow(() -> new NoSuchElementException("Couldn't find!")))
                .build();

        Employee employee2 = Employee.builder()
                .firstName("Gosho")
                .lastName("Goshov")
                .phoneNumber("0889888888")
                .build();

        Employee employee3 = Employee.builder()
                .firstName("Misho")
                .lastName("Mishov")
                .phoneNumber("0899988888")
                .build();

        employeeRepository.save(employee1);
        employeeRepository.save(employee2);
        employeeRepository.save(employee3);

        System.out.println("3 Employee list has been saved");
    }
}
