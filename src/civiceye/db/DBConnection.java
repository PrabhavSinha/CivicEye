// CivicEye | Module: Database Layer | DBConnection.java
// Manages the single shared PostgreSQL JDBC connection
// Change PASSWORD to match your pgAdmin setup

package civiceye.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL      = "jdbc:postgresql://localhost:5432/civiceye";
    private static final String USER     = "postgres";
    private static final String PASSWORD = "Parv123@"; // <-- change this

    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("[DB] Connected to PostgreSQL - civiceye database");
            } catch (ClassNotFoundException e) {
                System.out.println("[DB ERROR] Driver not found: " + e.getMessage());
                System.out.println("           Make sure postgresql jar is in lib/ folder");
            } catch (SQLException e) {
                System.out.println("[DB ERROR] Connection failed: " + e.getMessage());
                System.out.println("           Check your password and that PostgreSQL is running");
            }
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("[DB] Connection closed.");
            } catch (SQLException e) {
                System.out.println("[DB ERROR] Could not close connection: " + e.getMessage());
            }
        }
    }
}