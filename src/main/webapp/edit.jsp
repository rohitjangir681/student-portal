<%@ page import="com.student.model.Student" %>
<% Student student = (Student) request.getAttribute("student"); %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Student</title>
</head>
<body>
    
    <h1>Edit Student id: <%= student.getId() %></h1>

     <form action="/student" method="POST">
        <input type="hidden" name="id" value="<%= student.getId() %>">
        <label for="name">Name:</label>
        <input type="text" id="name" value="<%= student.getName() %>" name="name" placeholder="Enter your name">
        <br>

        <label for="email">Email:</label>
        <input type="email" id="email" value="<%= student.getEmail() %>" name="email" placeholder="Enter your email">
        <br>

        <label for="age">Age:</label>
        <input type="number" id="age" value="<%= student.getAge() %>" name="age" placeholder="Enter you age">
        <br>
        
        <button type="submit">Update</button>
    </form>

</body>
</html>