import java.sql.*;

public class OracleConnectionTest {
    public static void main(String[] args) 
    {
        String url = "jdbc:oracle:thin:@localhost:1521/FREE"; // Change if needed
        String user = "GANU";
        String pass = "123";

        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Connect to Oracle
            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Connected to Oracle successfully!");

            Statement stmt = conn.createStatement();

            // Create test table
            String createTable = "CREATE TABLE test_table (id NUMBER, name VARCHAR2(50))";
            try {
                stmt.executeUpdate(createTable);
                System.out.println("✅ Table created.");
            } catch (SQLException e) {
                System.out.println("ℹ️ Table may already exist, skipping creation.");
            }

            // Insert sample data
            stmt.executeUpdate("INSERT INTO test_table VALUES (1, 'Hello Oracle')");
            System.out.println("✅ Data inserted.");

            // Query the table
            ResultSet rs = stmt.executeQuery("SELECT * FROM test_table");

            while (rs.next()) {
                System.out.println("Row: id=" + rs.getInt("id") +
                                   ", name=" + rs.getString("name"));
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}