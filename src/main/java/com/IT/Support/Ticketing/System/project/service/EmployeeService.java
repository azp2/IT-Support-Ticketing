package com.IT.Support.Ticketing.System.project.service;

import com.IT.Support.Ticketing.System.project.entity.Employee;
import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    Employee updateEmployee(Long id, Employee employeeDetails);
    Employee updateEmployeeStatus(Long id, boolean active);
    void deleteEmployee(Long id);
}