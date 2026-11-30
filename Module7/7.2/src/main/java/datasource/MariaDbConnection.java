package datasource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MariaDbConnection {

    private static final String URL = "jdbc:mariadb://localhost:3306/currency_converter";
    private static final String USER = "root";
    private static final String PASSWORD = "admin123";

    private static Connection conn = null;

    private MariaDbConnection() {
    }

    public static synchronized Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed() || !conn.isValid(2)) {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return conn;
    }

    public static synchronized void terminate() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Closing the connection failed: " + e.getMessage());
            } finally {
                conn = null;
            }
        }
    }
}
