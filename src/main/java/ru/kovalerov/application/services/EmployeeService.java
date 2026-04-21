package ru.kovalerov.application.services;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.kovalerov.application.dto.EmployeeDto;
import ru.kovalerov.application.models.Employee;
import ru.kovalerov.application.repository.EmployeeRepository;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;


    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Сотрудник с id " + id + " не найден"));

        return EmployeeDto.builder()
                .id(employee.getId())
                .fullName(employee.getFullName())
                .position(employee.getPosition())
                .hireDate(employee.getHireDate())
                .phone(employee.getPhone())
                .salary(employee.getSalary() != null ? Float.valueOf(employee.getSalary()) : null)
                .storeId(employee.getStore() != null ? employee.getStore().getId() : null)
                .storeName(employee.getStore() != null ? employee.getStore().getName() : null)
                .build();
    }

//    private List<Employee> getAllEmployees() {
//
//    }
}
