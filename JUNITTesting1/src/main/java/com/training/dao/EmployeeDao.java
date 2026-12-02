package com.training.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.training.model.Employee;

public interface EmployeeDao {

	
	public boolean insertOneEmployeeData(Employee e) throws SQLException, ClassNotFoundException;
	
	public boolean updateEmployeeSalary(int id,double salary) throws SQLException, ClassNotFoundException;
	
	public ResultSet getEmployeeData(int empid) throws SQLException, ClassNotFoundException;
	
	public boolean deleteEmployeeData(int id) throws SQLException, ClassNotFoundException;
		
}
