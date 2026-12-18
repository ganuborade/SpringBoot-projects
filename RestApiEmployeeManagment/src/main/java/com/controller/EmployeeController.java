package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Employee;
import com.service.EmployeeService;

@RestController
@RequestMapping("/app")
public class EmployeeController {

	@Autowired
	EmployeeService service;

	@PostMapping("/save")
	public ResponseEntity<String> insert(@RequestBody Employee emp) {
		return service.insert(emp);
	}

	@PostMapping("/saveAll")
	public ResponseEntity<String> insert(@RequestBody List<Employee> emp) {
		return service.insertAll(emp);
	}
	@GetMapping("/get")
	public ResponseEntity<List<Employee>> getAll() {
		return service.getAll();
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<Employee> get(@PathVariable("id") int id) {
		return service.getById(id);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteById(@PathVariable("id") int id) {
		return service.deleteEmployee(id);
	}
}
