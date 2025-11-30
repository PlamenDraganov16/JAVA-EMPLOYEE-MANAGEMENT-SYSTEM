package com.tu.employeemanagementapp.repository;

import org.springframework.stereotype.Repository;

@Deprecated
@Repository
public class GreeringRepository {
    public String sayHello() {
        return "Hello";
    }
}
