package com;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
@Component
@ConfigurationProperties(prefix="employee")
public class EmployeeConfig {

	
	private int id;
	private String name;
	private List<String> projects;
	private Map<Integer,String>experiance;
	
	@Autowired
	Department dept;
	
	
	public EmployeeConfig() {
		
	}

	
	public Department getDept() {
		return dept;
	}


	public void setDept(Department dept) {
		this.dept = dept;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getProjects() {
		return projects;
	}

	public void setProjects(List<String> projects) {
		this.projects = projects;
	}

	public Map<Integer, String> getExperiance() {
		return experiance;
	}

	public void setExperiance(Map<Integer, String> experiance) {
		this.experiance = experiance;
	}


	@Override
	public String toString() {
		return "EmployeeConfig [id=" + id + ", name=" + name + ", projects=" + projects + ", experiance=" + experiance
				+ ", dept=" + dept + "]";
	}

//
//	public void printDept()
//	{
//		System.out.println("Department Id: "+dept.getId());
//		System.out.println("Department Name: "+dept.getName());
//		System.out.println("Department Location: "+dept.getLocation());
//	}
//	

	
	
	
}
