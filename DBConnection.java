import javax.swing.*;
import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static Connection getConnection() {
        try {
            Class.forName(DRIVER_CLASS);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(
                null,
                "MySQL JDBC driver not found.\n"
                    + "Make sure the jar is on the classpath.\n\n"
                    + "Details: " + e.getMessage(),
                "Driver Error",
                JOptionPane.ERROR_MESSAGE
            );
            return null;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                null,
                "Database connection failed.\n"
                    + "Please make sure MySQL is running and the database 'library_db' exists.\n\n"
                    + "Details: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
            return null;
        }
    }
}
