package com.tecsacon.SpringBoot_Rest_API.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tecsacon.SpringBoot_Rest_API.entity.Employee;
import com.tecsacon.SpringBoot_Rest_API.service.EmployeeService;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
	
	@Autowired
	EmployeeService service;
	@GetMapping
	public List<Employee> getEmployeeDetails(){
		return service.getDetails();
	}
	
	@PostMapping   //insert values into table
	public Employee createEmployeeDetails(@RequestBody Employee emp) {
		return service.createEmployee(emp);
	}
	
	@GetMapping("/{employeeid}")
	public Optional<Employee> getEmpById(@PathVariable("empid")long id){
		return service.getDetailsbyId(id);
	}
	
	@DeleteMapping("/{empId}")
	public void deleteEmployeeById(@PathVariable("empId")long id) {
		service.deleteDetailsById(id);
	}

}
