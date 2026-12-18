package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.entity.Employee;
import com.repository.EmployeeReposetory;

@Service
public class EmployeeService {

	@Autowired
	EmployeeReposetory repo;

	public String insertAll(List<Employee> emp) {
		if (!emp.isEmpty()) {
			repo.saveAll(emp);
			return "Employees data added";
		}

		return "Employees not found";
	}
	public String insert(Employee emp) {
		if (emp != null) {
			repo.save(emp);
			return "Employee data added";
		}

		return "Employee not found";
	}

	public List<Employee> getAll(Pageable pageable) {
		return repo.findAll(pageable).getContent();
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
