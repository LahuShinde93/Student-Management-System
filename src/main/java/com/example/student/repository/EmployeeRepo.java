package com.example.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

}
