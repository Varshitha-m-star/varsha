//hiiii
package com.jsp.Employee.CRUD.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Employee.CRUD.entity.Employee;
import com.jsp.Employee.CRUD.service.EmployeeService;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService emService;

    @PostMapping("/insert")
    public Employee saveEmp(@RequestBody Employee e) {

        return emService.saveEmployee(e);

    }
}
