<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.*,login.*"
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login Result</title>
    <style>
        /* General reset */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            color: #333;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            flex-direction: column;
        }

        h3 {
            font-size: 28px;
            color: #4CAF50;
            margin-bottom: 20px;
        }

        div {
            text-align: center;
            margin-top: 20px;
        }

        a {
            text-decoration: none;
            font-size: 18px;
            color: #007BFF;
            margin: 10px 0;
            display: inline-block;
            padding: 8px 20px;
            border-radius: 5px;
            background-color: #f0f0f0;
            transition: background-color 0.3s ease, color 0.3s ease;
        }

        a:hover {
            background-color: #007BFF;
            color: #fff;
        }

        a:active {
            background-color: #0056b3;
        }

        .error {
            color: #FF4136;
        }

        .success {
            color: #4CAF50;
        }
    </style>
</head>
<body>
    <% boolean result = (boolean) request.getAttribute("result"); %>

    <% if (result) { %>
        <h3 class="success">Welcome back!</h3>
        <div>
            <a href="add.html">Add Books</a><br>
            <a href="delete.html">Delete Book</a><br>
            <a href="update.html">Update Book</a><br>
            <a href="view">View All Books</a>
        </div>
    <% } else { %>
        <h3 class="error">Login Failed. Please try again.</h3>
        <div>
            <a href="login.html">Go to Login Page</a>
        </div>
    <% } %>
</body>
</html>
