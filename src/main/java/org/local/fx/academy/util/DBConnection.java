package org.local.fx.academy.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database Configuration
    private static final String URL = "jdbc:postgresql://localhost:5432/academy_db";
    private static final String USER = "postgres"; 
    private static final String PASSWORD = "pass";

    // Singleton instance
    private static DBConnection instance;
    private Connection connection;

    // Private constructor to prevent direct instantiation
    private DBConnection() {
        try {
            // Load PostgreSQL Driver
            Class.forName("org.postgresql.Driver");

            // Establish Connection
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connection to PostgreSQL successful!");

        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
    }

    // Public method to access the single instance
    public static Connection getConnection() {
        if (instance == null) {
            instance = new DBConnection();
        } else {
            try {
                // Reconnect if the connection is closed
                if (instance.connection == null || instance.connection.isClosed()) {
                    instance = new DBConnection();
                }
            } catch (SQLException e) {
                System.err.println("Error checking connection status: " + e.getMessage());
            }
        }
        return instance.connection;
    }
}