package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Employee;
import com.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository repo;

	public Employee addEmployee(Employee emp) {
		
		return repo.save(emp);
	}

	public List<Employee> getAll() {
		return repo.findAll();
		
	}

	public Employee getById(long id) {
		
		return repo.findById(id).orElse(null);
	}

	public List<Employee> getByName(String name) {
		return repo.findByName(name);
		
	}

	public List<Employee> getByAddress(String address) {
		
		return repo.findByAddress(address);
	}

	public List<Employee> getByJob(String job) {
		
		return repo.findByJob(job);
	}
	
	
}
