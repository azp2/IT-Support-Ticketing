package com.IT.Support.Ticketing.System.project.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.IT.Support.Ticketing.System.project.entity.Employee;


@Component
public class EmployeeValidator implements Validator {

    private static final String EMPLOYEE_NUMBER_PATTERN = "^EMP-\\d{3,}$";

    @Override
    public boolean supports(Class<?> clazz) {
        return Employee.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Employee employee = (Employee) target;
        if (employee.getEmployeeNumber() != null
                && !employee.getEmployeeNumber().matches(EMPLOYEE_NUMBER_PATTERN)) {
            errors.rejectValue("employeeNumber", "employeeNumber.invalidFormat",
                    "Employee number must follow the pattern EMP-XXX (e.g. EMP-1001)");
        }
    }
}
