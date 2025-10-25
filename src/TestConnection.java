import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        // Update this with your actual root password
        String url = "jdbc:mysql://localhost:3306/mysql?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "password"; // Replace with your actual password
        System.err.println("Testing MySQL connection...");
        try {
            // Load the JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Try connecting
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected successfully!");

            // Close connection
            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver not found! Check your lib folder and classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Connection failed! Check your credentials or MySQL server status.");
            e.printStackTrace();
        }
    }
}
