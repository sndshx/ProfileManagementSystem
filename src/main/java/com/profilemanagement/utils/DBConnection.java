package com.profilemanagement.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/user";
            String username = "root";
            String password = "2006";

            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");
            return conn;

        } catch (Exception e) {
            System.out.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }
}