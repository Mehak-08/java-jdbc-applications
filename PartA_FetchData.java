import java.sql.*;

public class PartA_FetchData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc_demo";
        String user = "root";      // your MySQL username
        String pass = "yourpassword"; // replace with your MySQL password

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            Statement stmt = con.createStatement();

            // Create sample table if not exists
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS employees (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(50), salary DOUBLE)");
            stmt.executeUpdate("INSERT INTO employees (name, salary) VALUES ('Mehak', 50000), ('Aman', 45000), ('Riya', 60000)");

            // Fetch data
            ResultSet rs = stmt.executeQuery("SELECT * FROM employees");
            System.out.println("Employee Data:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getDouble("salary"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
