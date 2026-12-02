package springJdbcTasks;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeRowMapper implements RowMapper<Employee> {
    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
        Employee employee = new Employee();
        
        // Oracle column names are retrieved as UPPERCASE by default
        
        employee.setId(rs.getInt("eid"));
        employee.setName(rs.getString("ename"));
        employee.setDepartment(rs.getString("dept"));
        employee.setSalary(rs.getDouble("sal"));
        employee.setPhone(rs.getLong("phone"));
        
        return employee;
    }
}
