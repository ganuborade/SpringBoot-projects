package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Employee;
import com.service.EmployeeService;

@RestController
@RequestMapping("/app")
public class EmployeeController {

	@Autowired
	EmployeeService service;

	@PostMapping("/save")
	public String insert(@RequestBody Employee emp) {
		return service.insert(emp);
	}

	@PostMapping("/saveAll")
	public String insertALl(@RequestBody List<Employee> emp) {
		return service.insertAll(emp);
	}

	@GetMapping("/get")
	public List<Employee> getAll(
	        @RequestParam(defaultValue = "1") int pageNo,
	        @RequestParam(defaultValue = "1") int pageSize) {
	    return service.getAll(PageRequest.of(pageNo - 1, pageSize,Sort.by("employeeId").descending()));
	}


	@GetMapping("/get/{id}")
	public Employee get(@PathVariable("id") int id) {
		return service.getById(id);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteById(@PathVariable("id") int id) {
		return service.deleteEmployee(id);
	}
}
