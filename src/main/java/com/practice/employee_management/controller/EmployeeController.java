package com.practice.employee_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.employee_management.entity.Employee;
import com.practice.employee_management.repository.EmployeeRepository;
import com.practice.employee_management.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	   @Autowired
	    private EmployeeService service;
	   
	   @Autowired
	    private EmployeeRepository repository;

	    @PostMapping("/add")
	    public Employee saveEmployee(@RequestBody Employee employee) {
	        return service.saveEmployee(employee);
	    }

	    @GetMapping("/fetch")
	    public List<Employee> getAllEmployees() {
	        return service.getAllEmployees();
	    }

	    @GetMapping("/get{id}")
	    public Employee getEmployee(@PathVariable Long id) {
	        return service.getEmployeeById(id);
	    }

	    @PutMapping("/update{id}")
	    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
	        return service.updateEmployee(id, employee);
	    }

	    @DeleteMapping("/delete{id}")
	    public String deleteEmployee(@PathVariable Long id) {
	        service.deleteEmployee(id);
	        return "Employee deleted successfully";
	    }

	    @GetMapping("/department/{department}")
	    public List<Employee> getByDepartment(@PathVariable String department) {
	        return service.getEmployeeByDepartment(department);
	    }

	    @GetMapping("/page")
	    public Page<Employee> getEmployees(
	            @PageableDefault(page = 0, size = 2) Pageable pageable) {

	        return repository.findAll(pageable);
	    }
	    
	    @GetMapping("/sorted")
	    public List<Employee> getEmployeesSorted() {
	        return repository.findAll(Sort.by("salary").descending());
	    }
	    
	    @GetMapping("/search/{name}")
	    public List<Employee> searchEmployee(@PathVariable String name) {
	        return repository.findByNameContaining(name);
	    }
}
