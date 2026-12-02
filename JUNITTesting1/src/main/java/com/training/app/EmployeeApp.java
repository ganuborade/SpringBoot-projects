package com.training.app;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.training.model.Employee;
import com.training.service.EmployeeServiceImpl;

public class EmployeeApp {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
		Employee e=new Employee();
		e.seteName("Sam");
		e.setDept("Sales");
		e.setSalary(35000.0);
		
//		int data = new EmployeeServiceImpl().insertOneEmployeeData(e);
//		if(data>0)
//		{
//			System.out.println("Employee data inserted successfully");
//		}
//		else
//		{
//			System.out.println("Employee data not inserted");
//		}
		
		int id=1;
		ResultSet emp =new EmployeeServiceImpl().getEmployeeData(id);
		if(emp.next())
		{
			System.out.println("Employee Id: "+emp.getInt("employee_id"));
			System.out.println("Employee Name: "+emp.getString("name"));
			System.out.println("Employee Department: "+emp.getString("department"));
			System.out.println("Employee Salary: "+emp.getDouble("salary"));
		}
		
//		int k = new EmployeeServiceImpl().updateEmployeeSalary(50000, 1);
//		if(k>0)
//		{
//			System.out.println("Employee data updated");
//		}
//		else
//		{
//			System.out.println("Employee data not updated");
//		}
		
//		int l = new EmployeeServiceImpl().deleteEmployeeData(1);
//		if(l>0)
//		{
//			System.out.println("Employee data deleted");
//		}
//		else
//		{
//			System.out.println("Employee data not deleted");
//		}
	}

}
