package com.student.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch(ClassNotFoundException e){
            e.printStackTrace();
        }

        String url = "jdbc:mysql://mysql:3306/student_db";
        String username = "student";
        String password = "password";

        

        return DriverManager.getConnection(url, username, password);
    }
}
