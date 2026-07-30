package com.IT.Support.Ticketing.System.project.repository;

import com.IT.Support.Ticketing.System.project.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    boolean existsByEmail(String email);
    boolean existsByEmployeeNumber(String employeeNumber);
}