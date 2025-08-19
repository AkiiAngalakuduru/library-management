package com.tecsacon.SpringBoot_Rest_API.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.tecsacon.SpringBoot_Rest_API.entity.Employee;
import com.tecsacon.SpringBoot_Rest_API.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository repo;
	public List<Employee> getDetails(){
		return repo.findAll();
	}

}