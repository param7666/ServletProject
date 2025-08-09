<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.*,addBooks.*,register.*"
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Details</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            color: #333;
            display: flex;
            justify-content: center;
            align-items: center;
            flex-direction: column;
            height: 100vh;
            margin: 0;
        }

        .book-container {
            width: 80%;
            max-width: 900px;
            background-color: #fff;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
            margin-bottom: 20px;
        }

        h2 {
            text-align: center;
            font-size: 28px;
            margin-bottom: 20px;
            color: #333;
        }

        .book-details {
            display: flex;
            flex-direction: column;
            margin-bottom: 15px;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
        }

        .book-details p {
            font-size: 16px;
            margin: 5px 0;
        }

        .book-details span {
            font-weight: bold;
            color: #0056b3;
        }

        .back-link {
            margin-top: 20px;
            text-align: center;
        }

        .back-link a {
            padding: 10px 20px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            transition: background-color 0.3s;
        }

        .back-link a:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>

    <h2>Book Details</h2>

    <% 
        ArrayList<Book> books = (ArrayList<Book>) request.getAttribute("books");
        for (Book book : books) {
    %>
        <div class="book-container">
            <div class="book-details">
                <p><span>Book ID:</span> <%= book.getId() %></p>
                <p><span>Book Name:</span> <%= book.getName() %></p>
                <p><span>Book Author:</span> <%= book.getAuthor() %></p>
                <p><span>Book Price:</span> <%= book.getPrice() %></p>
                <p><span>Book Quantity:</span> <%= book.getQty() %></p>
            </div>
        </div>
    <% } %>

    <div class="back-link">
        <a href="addBooks.html">Go Back to Add Books</a>
    </div>

</body>
</html>
