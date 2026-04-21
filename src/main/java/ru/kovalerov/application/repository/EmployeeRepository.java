package ru.kovalerov.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.kovalerov.application.models.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
