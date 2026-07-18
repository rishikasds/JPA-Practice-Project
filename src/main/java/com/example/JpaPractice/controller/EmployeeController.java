package com.example.JpaPractice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.JpaPractice.entity.Employee;
import com.example.JpaPractice.repo.EmployeeRepo;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeRepo empRepo;
	
@PostMapping("/api/employee")
public ResponseEntity<Employee> addEmp(@RequestBody Employee e) {
	return new ResponseEntity<>(empRepo.save(e),HttpStatus.CREATED);
//	System.out.println(e);
	}

@GetMapping("/api/employees")
public ResponseEntity<List<Employee>> getEmployees() {
	return new ResponseEntity<>(empRepo.findAll(),HttpStatus.OK);
	}

@GetMapping("/api/employee/{id}")
public ResponseEntity<Employee> getEmp(@PathVariable Long id) {
	Optional<Employee> emp = empRepo.findById(id);
	if(emp.isPresent()) {
	return new ResponseEntity<>(emp.get(),HttpStatus.OK);
	}
	else {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
  }

@PutMapping("/api/employees/{id}")
public ResponseEntity<Employee> updateEmp(@PathVariable Long id, @RequestBody Employee e) {
	Optional<Employee> emp = empRepo.findById(id);
	if(emp.isPresent()) {
		emp.get().setAge(e.getAge());
		emp.get().setName(e.getName());
		return new ResponseEntity<>(empRepo.save(emp.get()),HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
  }


@DeleteMapping("/api/employee/{id}")
public ResponseEntity<Void> delEmp(@PathVariable Long id) {
	Optional<Employee> emp = empRepo.findById(id);
	if(emp.isPresent()) {
		empRepo.deleteById(id);
	return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	else {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
  }

    
}
