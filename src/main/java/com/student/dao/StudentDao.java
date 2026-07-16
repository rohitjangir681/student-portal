package com.student.dao;

import com.mysql.cj.protocol.Resultset;
import com.student.model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.student.util.DBConnection;;

public class StudentDao {
    public boolean saveStudent(Student student) {

        String sql = "INSERT INTO students(name, email, age) VALUES (?, ?, ?)";
        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement prepareStatement = connection.prepareStatement(sql);) {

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

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement prepareStatement = connection.prepareStatement(sql);) {

            ResultSet resultset = prepareStatement.executeQuery();

            while (resultset.next()) {
                int id = resultset.getInt("id");
                String name = resultset.getString("name");
                String email = resultset.getString("email");
                int age = resultset.getInt("age");

                Student student = new Student(id, name, email, age);

                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;

    }

    public Student getStudentById(int id){

        Student student = null;

        String sql = "SELECT * FROM students WHERE id = ?";

        try(
            Connection connection = DBConnection.getConnection();
            PreparedStatement prepareStatement = connection.prepareStatement(sql);
        ){
            prepareStatement.setInt(1, id);
            ResultSet resultSet = prepareStatement.executeQuery();

           if(resultSet.next()){
                int studentId = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                int age = resultSet.getInt("age");
                student = new Student(studentId, name, email, age);
           }

        } catch(SQLException e){
            e.printStackTrace();
        }

        return student;
    }   

    public boolean updateStudent(Student student){

        String sql = "UPDATE students SET name = ?, email = ?, age = ? WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ){
            
          preparedStatement.setString(1, student.getName());
          preparedStatement.setString(2, student.getEmail());
          preparedStatement.setInt(3, student.getAge());
          preparedStatement.setInt(4, student.getId());
          int row =  preparedStatement.executeUpdate();

          return row > 0;

        } catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteStudent(int id){
        String sql = "DELETE FROM students WHERE id = ?";

        try(
            Connection connection = DBConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ){

            preparedStatement.setInt(1, id);
            int row = preparedStatement.executeUpdate();

            return row > 0;

        } catch(SQLException e){
            e.printStackTrace();
        }

        return false;
    }
}
