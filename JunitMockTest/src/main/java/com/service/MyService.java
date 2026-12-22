package com.service;

import com.entity.Employee;
import com.repository.MyData;

public class MyService {

	private MyData data;

	public MyService(MyData data) {
		super();
		this.data = data;
	}
	
	public String getEmpRequirement(int id) {
		 Employee employee = data.findById(id);
		 
		   if(employee==null) {
			    return "Employee Not found!";
		   }
		   
		   return employee.getName();
	}

	public String register(Employee emp) {
		  if(emp==null) {
			   throw new IllegalArgumentException("Emp not found!");
		  }
		  
		  data.save(emp);
		  return "Data inserted";
		  
	}
	
}
