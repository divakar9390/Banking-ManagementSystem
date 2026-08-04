package com.bank.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection{
    public static Connection getConnection() throws SQLException{
        String url = "jdbc:mysql://localhost:3306/bank";
        String user = "root";
        String password = "root";
        Connection con = null;
        try {
             con = DriverManager.getConnection(url, user, password);
             
             return con;
        
        } catch (SQLException e) {
           
            e.printStackTrace();
            return null;
           
        }
    }
}
