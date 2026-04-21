package ru.kovalerov.application.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class EmployeeDto {
    private Long id;
    private String fullName;
    private String position;
    private LocalDate hireDate;
    private String phone;
    private Float salary;
    private Long storeId;
    private String storeName;
}