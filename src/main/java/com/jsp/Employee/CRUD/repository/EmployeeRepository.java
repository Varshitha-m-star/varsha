package com.jsp.Employee.CRUD.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Employee.CRUD.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	

}
