package com.blooddonation.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // For SQLite
    private static final String URL = "jdbc:sqlite:/Users/pramodraineni/Downloads/jdbc:sqlite:blood_donation.db";
    
    // For MySQL (Uncomment and use if using MySQL/XAMPP)
    // private static final String URL = "jdbc:mysql://localhost:3306/lifeflow";
    // private static final String USER = "root";
    // private static final String PASSWORD = "";
//Connection Request for Data Base
    public static Connection connect() {
        Connection conn = null;
        try {
            // Load SQLite Driver
            Class.forName("org.sqlite.JDBC");
            
            // Create Connection
            conn = DriverManager.getConnection(URL);
            System.out.println("Connected to database successfully.");
            
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }
}
