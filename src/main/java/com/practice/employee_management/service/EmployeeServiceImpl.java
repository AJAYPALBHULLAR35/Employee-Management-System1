package com.practice.employee_management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.employee_management.entity.Employee;
import com.practice.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	    @Autowired
	    private EmployeeRepository repository;

	    @Override
	    public Employee saveEmployee(Employee employee) {
	        return repository.save(employee);
	    }

	    @Override
	    public List<Employee> getAllEmployees() {
	        return repository.findAll();
	    }

	    @Override
	    public Employee getEmployeeById(Long id) {
	        return repository.findById(id).orElse(null);
	    }

	    @Override
	    public Employee updateEmployee(Long id, Employee employee) {

	        Employee existing = repository.findById(id).orElse(null);

	        existing.setName(employee.getName());
	        existing.setEmail(employee.getEmail());
	        existing.setDepartment(employee.getDepartment());
	        existing.setSalary(employee.getSalary());

	        return repository.save(existing);
	    }
	
	    @Override
	    public void deleteEmployee(Long id) {
	        repository.deleteById(id);
	    }

	    @Override
	    public List<Employee> getEmployeeByDepartment(String department) {
	        return repository.findByDepartment(department);
	    }

}
