package com.repository;

import com.entity.Employee;

public interface MyData {

	  public Employee findById(int id);
	  
	  public Employee save(Employee emp);
}
