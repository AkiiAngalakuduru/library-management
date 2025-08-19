package com.tecsacon.SpringBootProject2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tecsacon.SpringBootProject2.entity.EmployeeDetails;
import com.tecsacon.SpringBootProject2.repository.EmployeeRepository;


@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository emprepo;
	
	public List<EmployeeDetails> fetchAllRecords(){
		return emprepo.findAll();
	}
	
	public EmployeeDetails insertNewRecord(EmployeeDetails details){
		return emprepo.save(details);
	}
	
	public EmployeeDetails fetchRecordById(long id){
		return emprepo.findById(id);
	}
	
	public EmployeeDetails updateRecordById(long id,EmployeeDetails employeeDetails) {
		EmployeeDetails existingDetails=fetchRecordById(id);
		existingDetails.setId(id);
		existingDetails.setFirstName(newDetails.getFirstName());
		existingDetails.setLastName(newDetails.getLastName());
		existingDetails.setEmailId(newDetails.getEmailId());
		return insertNewRecord(existingDetails);
		
	}
	public void deleteRecordById(long id){
		emprepo.deleteById(id);
	}

}
