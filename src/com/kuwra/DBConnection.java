package com.kuwra;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton Pattern: Ensures only one database connection is active.
 * This prevents resource leaks and optimizes performance.
 */
public class DBConnection {
    private static Connection connection = null;

    // Private constructor prevents other classes from creating new instances
    private DBConnection() {}

    public static Connection getInstance() {
        if (connection == null) {
            try {
                // Set the Wallet path for Oracle Cloud
                System.setProperty("oracle.net.tns_admin", "/Users/mac/Exam/wallet");

                Class.forName("oracle.jdbc.OracleDriver");
                String dbUrl = "jdbc:oracle:thin:@hospitaldb_high";
                String dbUser = "admin";
                String dbPass = "Your_Password"; // Replace with your actual password

                connection = DriverManager.getConnection(dbUrl, dbUser, dbPass);
                System.out.println("✅ Database Connection Established successfully.");
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("❌ Connection Failed: " + e.getMessage());
            }
        }
        return connection;
    }
}
