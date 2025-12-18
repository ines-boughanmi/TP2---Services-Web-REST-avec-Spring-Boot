package com.example.rest.ws.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.rest.ws.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Spring Data JPA génère automatiquement l'implémentation
    // Méthodes disponibles : save(), findAll(), findById(), deleteById(), etc.
}