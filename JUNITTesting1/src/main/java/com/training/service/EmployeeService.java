package com.training.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.training.model.Employee;

public interface EmployeeService {

	public boolean insertOneEmployeeData(Employee e) throws SQLException, ClassNotFoundException;
	
	public boolean updateEmployeeSalary(int id,double salary) throws ClassNotFoundException, SQLException;
	
	public ResultSet getEmployeeData(int empid) throws SQLException, ClassNotFoundException;
	
	public boolean deleteEmployeeData(int id) throws SQLException,ClassNotFoundException;;
}
