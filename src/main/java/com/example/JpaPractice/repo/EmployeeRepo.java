package com.example.JpaPractice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JpaPractice.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long>{
	
	

}
