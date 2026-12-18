package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.entity.Employee;
import com.repository.EmployeeReposetory;

@Service
public class EmployeeService {

	@Autowired
	EmployeeReposetory repo;

	public ResponseEntity<String> insert(Employee emp) {
		System.out.println(emp);
		if (emp.getEmployeeName().isEmpty()) {
			repo.save(emp);
			return ResponseEntity.ok("Employee data added");
		}

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
	}

	public ResponseEntity<String> insertAll(List<Employee> emp) {
		if (!emp.isEmpty()) {
			repo.saveAll(emp);
			return ResponseEntity.ok("Employees data added");
		}

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
	}

	public ResponseEntity<List<Employee>> getAll() {
		List<Employee> all = repo.findAll();
		if (!all.isEmpty()) {
			return ResponseEntity.ok(all);
		}

		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	public ResponseEntity<Employee> getById(int id) {
		Employee emp = repo.findById(id).orElse(null);
		if (emp != null) {
			return ResponseEntity.ok(emp);
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	public ResponseEntity<String> deleteEmployee(int id) {
		Employee byId = repo.findById(id).orElse(null);
		if (byId != null) {

			repo.deleteById(id);
			return ResponseEntity.ok("Employee data deleted");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
	}
}
