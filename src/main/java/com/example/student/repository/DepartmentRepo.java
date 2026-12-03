package com.example.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student.entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Long> {
	

}
