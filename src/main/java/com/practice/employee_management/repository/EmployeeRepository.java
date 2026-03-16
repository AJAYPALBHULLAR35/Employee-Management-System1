package com.practice.employee_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.employee_management.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	List<Employee> findByDepartment(String department);
	List<Employee> findByNameContaining(String name);

}
