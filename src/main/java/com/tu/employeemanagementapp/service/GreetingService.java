package com.tu.employeemanagementapp.service;

import com.tu.employeemanagementapp.repository.GreeringRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Deprecated
public class GreetingService {

    private final GreeringRepository greetingRepository;

    public String greet(String name) {
        return greetingRepository.sayHello() +" " + name + "!";
    }
}
