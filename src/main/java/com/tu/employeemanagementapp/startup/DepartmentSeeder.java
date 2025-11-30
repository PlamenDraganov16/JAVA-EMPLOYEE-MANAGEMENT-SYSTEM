package com.tu.employeemanagementapp.startup;

import com.tu.employeemanagementapp.model.Department;
import com.tu.employeemanagementapp.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
@RequiredArgsConstructor
public class DepartmentSeeder implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;

    @Override
    public void run(String... args) throws Exception{
        Department department1 = new Department("construction");
        Department department2 = new Department("development");
        Department department3 = new Department("accounting");

        departmentRepository.save(department1);
        departmentRepository.save(department2);
        departmentRepository.save(department3);

        System.out.println("3 Department list has been saved");
    }
}
