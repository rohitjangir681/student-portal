<%@ page import="java.util.List" %>
    <%@ page import="com.student.model.Student" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Students</title>
            <style>
                tr, td {
                    padding: 11px;
                }
            </style>
        </head>

        <body>
            <h1>Student list</h1>

            <a href="create.html">Create</a>

            <% List<Student> students = (List<Student>) request.getAttribute("students");
                    %>

                    <table border="1">
                        <tr>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Age</th>
                            <th>Action</th>
                        </tr>

                        <% for(Student student : students){ %>

                            <tr>
                                <td><%= student.getName() %></td>
                                <td><%= student.getEmail() %></td>
                                <td><%= student.getAge() %></td>
                                <td>
                                    <a href="student?id=<%= student.getId() %>">Edit</a>
                                     |
                                    <a href="student?id=<%= student.getId() %>&action=delete">Delete</a>
                                </td>
                            </tr>

                        <% } %>

                    </table>




        </body>

        </html>