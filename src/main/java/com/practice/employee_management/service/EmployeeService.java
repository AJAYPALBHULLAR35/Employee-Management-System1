package com.practice.employee_management.service;

import java.util.List;

import com.practice.employee_management.entity.Employee;

public interface EmployeeService {

	    Employee saveEmployee(Employee employee);

	    List<Employee> getAllEmployees();

	    Employee getEmployeeById(Long id);

	    Employee updateEmployee(Long id, Employee employee);

	    void deleteEmployee(Long id);
	    
	    List<Employee> getEmployeeByDepartment(String department);

}
