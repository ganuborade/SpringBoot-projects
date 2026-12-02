package springJdbcTasks;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class EmployeeDao {

	public static final String QUERY_FOR_COUNT = "SELECT COUNT(*) FROM employee";
    private JdbcTemplate template;

    @Autowired
    public EmployeeDao(JdbcTemplate template) {
        this.template = template;
    }

    public int getProductCount() {
        
        return template.queryForObject(QUERY_FOR_COUNT, Integer.class);
    }
    
    
    
    // Requirement: Use JdbcTemplate.query() for Get All
    public List<Employee> getAllEmployees() {
        String sql = "SELECT * FROM employee";
        return template.query(sql, new EmployeeRowMapper());
    }

    // Requirement: Use JdbcTemplate.queryForObject() for Get By ID
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employee WHERE eid = ?";
        return template.queryForObject(sql, new EmployeeRowMapper(), id);
    }
}
