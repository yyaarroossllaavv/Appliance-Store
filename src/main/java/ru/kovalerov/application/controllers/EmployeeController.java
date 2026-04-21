package ru.kovalerov.application.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.kovalerov.application.dto.EmployeeDto;
import ru.kovalerov.application.models.Employee;
import ru.kovalerov.application.services.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

//    @GetMapping("/{id}")
//    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long id) {
//        EmployeeDto dto = employeeService.getEmployeeById(id);
//        return ResponseEntity.ok(dto);
//    }

    @GetMapping("/{id}")
    public EmployeeDto getEmployeeById(@PathVariable("id") Long id) {
        EmployeeDto dto = employeeService.getEmployeeById(id);
        return dto;
    }

}
