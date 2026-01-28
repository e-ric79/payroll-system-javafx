package com.example.payrollsystemgui;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class databaseconnection {

    public static Connection getConnection() throws SQLException {
        // Added serverTimezone and useSSL parameters for better compatibility
        String url = "jdbc:mysql://localhost:3306/payroll_db?serverTimezone=UTC&useSSL=false";
        String user = ""; //your database username
        String password = ""; //your database password

        return DriverManager.getConnection(url, user, password);
    }
}