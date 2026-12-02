package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.model.Employee;

//@Component("employeeService")
public class EmployeeService {

	@Autowired
	Employee emp;
	
	@Value("${company.name}")
	private String companyName;
	@Value("${company.location}")
	private String location;
	@Value("${company.employee-count}")
	private int companyEmpCount;
	
	@Value("${notification.enabled}")
	private boolean notification;
	
	public void display()
	{
		System.out.println(emp.getEmployeeId());
		System.out.println(emp.getEmplyeeName());
		System.out.println(emp.getDepartment());
		
		if(notification==true)
		{
			System.out.println(companyName);
			System.out.println(location);
			System.out.println(companyEmpCount);
		}
		else
		{
			System.out.println("Notification Not Enabled");
		}
		
	}
}
