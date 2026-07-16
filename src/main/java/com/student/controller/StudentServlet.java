package com.student.controller;

import java.io.IOException;
import java.util.List;

import com.student.dao.StudentDao;
import com.student.model.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StudentDao dao = new StudentDao();

        String id = request.getParameter("id");

        try {
            if (id == null) {
                String name = request.getParameter("name");

                if (name == null || name.trim().isEmpty()) {
                    response.setContentType("text/html");
                    response.getWriter().println("<h2>Name is required</h2>");
                    return;
                }

                String email = request.getParameter("email");

                if (email == null || email.trim().isEmpty()) {
                    showError(response, "Email is required.");
                    return;
                }

                String ageText = request.getParameter("age");

                if (ageText == null || ageText.trim().isEmpty()) {
                    showError(response, "Age is required");
                    return;
                }

                int age;

                try {
                    age = Integer.parseInt(ageText);
                } catch (NumberFormatException e) {
                    showError(response, "Age must be a valid number.");
                    return;
                }

                if (age <= 0) {
                    String message = "Age must be greater than 0";
                    showError(response, message);
                    return;
                }

                Student student = new Student(name, email, age);

                boolean isSaved = dao.saveStudent(student);

                response.setContentType("text/html");
                if (isSaved) {
                    response.sendRedirect("student");
                } else {
                    response.getWriter().println("<h2>Failed to save student.</h2>");
                }
            } else {
                int studentId = Integer.parseInt(id);
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String age = request.getParameter("age");
                int studentAge = Integer.parseInt(age);

                Student student = new Student(studentId, name, email, studentAge);

                boolean isUpdated = dao.updateStudent(student);

                response.setContentType("text/html");

                if (isUpdated) {
                    response.sendRedirect("student");
                } else {
                    response.getWriter().println("<h2>Failed to update student.</h2>");
                }
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        StudentDao dao = new StudentDao();

        String id = request.getParameter("id");

        String action = request.getParameter("action");

        try {
            if (id == null) {
                List<Student> students = dao.getAllStudents();

                request.setAttribute("students", students);

                RequestDispatcher dispatcher = request.getRequestDispatcher("/list.jsp");
                dispatcher.forward(request, response);
            } else if("delete".equals(action)){
                int studentId = Integer.parseInt(id);
                boolean isDeleted = dao.deleteStudent(studentId);

                if (isDeleted) {
                    response.sendRedirect("student");
                } else {
                    response.setContentType("text/html");
                    response.getWriter().println("<h2>Student not found.</h2>");
                }
            } else {
                int studentId = Integer.parseInt(id);

                Student student = dao.getStudentById(studentId);

                if (student == null) {
                    response.setContentType("text/html");
                    response.getWriter().println("Student not found.");
                } else {
                    request.setAttribute("student", student);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/edit.jsp");
                    dispatcher.forward(request, response);
                }

            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid student id");
        }

    }

    private void showError(HttpServletResponse response, String message) throws IOException {
        response.setContentType("text/html");
        response.getWriter().println("<h2>" + message + "</h2>");
    }

}