package com.student.controller;

import java.io.IOException;

import com.student.dao.StudentDao;
import com.student.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{

        String name = request.getParameter("name");

        if(name == null || name.trim().isEmpty()){
            response.setContentType("text/html");
            response.getWriter().println("<h2>Name is required</h2>");
            return;
        }

        String email = request.getParameter("email");

        if(email == null || email.trim().isEmpty()){
            showError(response, "Email is required.");
            return;
        }

        String ageText = request.getParameter("age");

        if(ageText == null || ageText.trim().isEmpty()){
            showError(response, "Age is required");
            return;
        }

        int age;

        try {
            age = Integer.parseInt(ageText);
        } catch(NumberFormatException e){
            showError(response, "Age must be a valid number.");
            return;
        }

        if(age <= 0){
            String message = "Age must be greater than 0";
            showError(response, message);
            return;
        }

        Student student = new Student(name, email, age);

        StudentDao dao = new StudentDao();
        boolean isSaved = dao.saveStudent(student);
        
        response.setContentType("text/html");
        if(isSaved){
            response.getWriter().println("<h2> Student saved successfully.</h2>");
        } else {
            response.getWriter().println("<h2>Failed to save student.</h2>");
        }
    }

    private void showError(HttpServletResponse response, String message) throws IOException {
        response.setContentType("text/html");
        response.getWriter().println("<h2>" + message + "</h2>");
    }

}