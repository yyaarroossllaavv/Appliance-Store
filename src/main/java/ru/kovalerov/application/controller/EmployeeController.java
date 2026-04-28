package ru.kovalerov.application.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.kovalerov.application.dto.EmployeeDto;
import ru.kovalerov.application.service.EmployeeService;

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
