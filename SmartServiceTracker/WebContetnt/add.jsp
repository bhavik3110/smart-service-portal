<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Service Request</title>
</head>
<body>
    <h2>Add New Service Request</h2>
    
    <form action="AddRequestServlet" method="post">
        <label>Description:</label><br>
        <input type="text" name="description" required><br><br>
        <input type="submit" value="Submit">
    </form>

    <br>
    <a href="index.jsp">Back to Home</a>
</body>
</html>