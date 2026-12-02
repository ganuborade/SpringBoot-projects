package com.training.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import com.training.dao.EmployeeDao;
import com.training.dao.EmployeeDaoImpl;
import com.training.model.Employee;

public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeDao dao = new EmployeeDaoImpl();

	@Override
	public boolean insertOneEmployeeData(Employee e) throws SQLException, ClassNotFoundException {
		
		if (e.getEmpid() <= 0) {
			System.out.println("Validation Failed: Emp id must be greater than 0");
			return false;
		}
		if (e.geteName() == null || e.geteName().trim().isEmpty() || e.geteName().equalsIgnoreCase("blank")) {
			System.out.println("Validation Failed: Name must not be null or empty");
			return false;
		}
		if (e.getDept() == null || e.getDept().trim().isEmpty() || e.getDept().equalsIgnoreCase("blank")) {
			System.out.println("Validation Failed: Department name must not be null or empty");
			return false;
		}
		if (e.getSalary() <= 0) {
			System.out.println("Validation Failed: Salary must be greater than 0");
			return false;
		}

		return dao.insertOneEmployeeData(e);
	}

	@Override
	public boolean updateEmployeeSalary(int id, double salary) throws ClassNotFoundException, SQLException {
		
		if (id <= 0) {
			System.out.println("Validation Failed: Invalid Employee ID");
			return false;
		}
		if (salary <= 0) {
			System.out.println("Validation Failed: Salary must be greater than 0");
			return false;
		}

		return dao.updateEmployeeSalary(id, salary);
	}

	@Override
	public ResultSet getEmployeeData(int empid) throws SQLException, ClassNotFoundException {
		if (empid <= 0) {
			System.out.println("Validation Failed: Invalid Employee ID");
			return null;
		}
		return dao.getEmployeeData(empid);
	}

	@Override
	public boolean deleteEmployeeData(int id) throws ClassNotFoundException, SQLException {
		if (id <= 0) {
			System.out.println("Validation Failed: Invalid Employee ID");
			return false;
		}
		return dao.deleteEmployeeData(id);
	}
}
