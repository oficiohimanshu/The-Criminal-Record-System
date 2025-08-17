import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/criminal_db",
                    "root",
                    "root");
        } catch (Exception e) {
            System.out.println("Error connecting to database: " + e.getMessage());
        }
        return con;
    }
}