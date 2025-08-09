<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.*,register.*"
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registration Result</title>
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
            margin-bottom: 20px;
        }

        .message {
            font-size: 20px;
            font-weight: bold;
            text-align: center;
            padding: 20px;
            border-radius: 5px;
            width: 80%;
            max-width: 400px;
        }

        .success {
            background-color: #4CAF50;
            color: white;
        }

        .fail {
            background-color: #FF4136;
            color: white;
        }

        a {
            text-decoration: none;
            font-size: 18px;
            color: #007BFF;
            margin-top: 20px;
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
    </style>
</head>
<body>
    <%
    int k = (Integer) request.getAttribute("k");
    %>

    <div class="message <% if(k > 0) { %>success<% } else { %>fail<% } %>">
        <h3>
            <%
            if(k > 0) {
                out.println("Registration Successful...");
            } else {
                out.println("Registration Failed...");
            }
            %>
        </h3>
    </div>

    <a href="register.html">Go to Registration Page</a>
</body>
</html>
