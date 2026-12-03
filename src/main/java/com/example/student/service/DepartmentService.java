package com.example.student.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.student.entity.Department;
import com.example.student.entity.Employee;
import com.example.student.repository.DepartmentRepo;

@Service
public class DepartmentService {

	private final DepartmentRepo departmentRepository;

	public DepartmentService(DepartmentRepo departmentRepository) {
		this.departmentRepository = departmentRepository;
	}

	@Transactional
	public Department saveDepartment(Department department) {

		if (department.getEmployees() != null) {
			for (Employee employee : department.getEmployees()) {
				employee.setDepartment(department);
			}
		}

		return departmentRepository.save(department);
	}
}