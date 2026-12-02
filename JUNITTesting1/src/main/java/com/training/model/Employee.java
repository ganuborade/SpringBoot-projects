package com.training.model;

public class Employee {
	private int empid;
	private String eName;
	private String dept;
	private double salary;

	public Employee(int empid, String eName, String dept, double salary) {
		this.empid = empid;
		this.eName = eName;
		this.dept = dept;
		this.salary = salary;
	}

	public Employee() {
	}

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String geteName() {
		return eName;
	}

	public void seteName(String eName) {
		this.eName = eName;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", eName=" + eName + ", dept=" + dept + ", salary=" + salary + "]";
	}
}
