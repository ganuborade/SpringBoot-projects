package com.training.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.training.connection.ConnectionProvider;
import com.training.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

	@Override
	public boolean insertOneEmployeeData(Employee e) throws SQLException, ClassNotFoundException {
		String sql = "INSERT INTO employee2(name, department, salary) VALUES(?, ?, ?)";

		try (Connection con = ConnectionProvider.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, e.geteName());
			ps.setString(2, e.getDept());
			ps.setDouble(3, e.getSalary());

			int rowsAffected = ps.executeUpdate();
			return rowsAffected > 0;
		}
	}

	@Override
	public ResultSet getEmployeeData(int empid) throws SQLException, ClassNotFoundException {
		
		Connection con = ConnectionProvider.getConnection();
		String sql = "SELECT employee_id, name, department, salary FROM employee2 WHERE employee_id = ?";

		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, empid);

		return ps.executeQuery();
	}

	@Override
	public boolean updateEmployeeSalary(int id, double salary) throws SQLException, ClassNotFoundException {
		String sql = "UPDATE employee2 SET salary = ? WHERE employee_id = ?";

		try (Connection con = ConnectionProvider.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setDouble(1, salary);
			ps.setInt(2, id);

			int rowsAffected = ps.executeUpdate();
			return rowsAffected > 0;
		}
	}

	@Override
	public boolean deleteEmployeeData(int id) throws SQLException, ClassNotFoundException {
		String sql = "DELETE FROM employee2 WHERE employee_id = ?";

		try (Connection con = ConnectionProvider.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			int rowsAffected = ps.executeUpdate();
			return rowsAffected > 0;
		}
	}
}
