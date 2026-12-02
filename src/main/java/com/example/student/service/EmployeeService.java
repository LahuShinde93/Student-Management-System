package com.example.student.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.student.entity.Employee;
import com.example.student.repository.EmployeeRepo;

@Service
public class EmployeeService {

	private final EmployeeRepo empRepo;

	public EmployeeService(EmployeeRepo empRepository) {
		this.empRepo = empRepository;
	}

	public Employee saveEmployees(Employee employee) {
		return empRepo.save(employee);
	}
	
	public List<Employee> getAllEmployees(){ 
		
		return empRepo.findAll();
	}
}
