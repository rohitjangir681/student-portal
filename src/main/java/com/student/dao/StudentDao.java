package com.student.dao;

import com.student.model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.student.util.DBConnection;;

public class StudentDao {
    public boolean saveStudent(Student student) {

        String sql = "INSERT INTO students(name, email, age) VALUES (?, ?, ?)";
        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement prepareStatement = connection.prepareStatement(sql);
        ) {
            
            prepareStatement.setString(1, student.getName());
            prepareStatement.setString(2, student.getEmail());
            prepareStatement.setInt(3, student.getAge());

            int rows = prepareStatement.executeUpdate();

            return rows > 0;


        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
        
    }
}
