package com.example.student.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.entity.Employee;
import com.example.student.service.EmployeeService;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

	private final EmployeeService empService;

	public EmployeeController(EmployeeService employeeService) {
		this.empService = employeeService;
	}

	@PostMapping("/register")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee emp) {
		return ResponseEntity.ok(empService.saveEmployees(emp));
	}

	@GetMapping("/getAll")
	public ResponseEntity<List<Employee>> getAllEmployees() {
		return ResponseEntity.ok(empService.getAllEmployees());
	}
}
