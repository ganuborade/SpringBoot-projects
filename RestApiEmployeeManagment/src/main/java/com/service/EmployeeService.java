package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Employee;
import com.repository.EmployeeReposetory;

@Service
public class EmployeeService {

	@Autowired
	EmployeeReposetory repo;

	public String insert(Employee emp) {
		if (emp != null) {
			repo.save(emp);
			return "Employee data added";
		}

		return "Employee not found";
	}

	public List<Employee> getAll() {
		return repo.findAll();
	}

	public Employee getById(int id) {
		return repo.findById(id).orElse(null);
	}

	public String deleteEmployee(int id) {
		Employee byId = repo.findById(id).orElse(null);
		if (byId != null) {

			repo.deleteById(id);
			return "Employee deleted";
		}
		return "Employee not found";
	}
}
