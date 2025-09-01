<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page session="true" %>
<%@ page import="com.model.Book" %>
<%
    Book book = (Book) request.getAttribute("book");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Book</title>
    <link rel="stylesheet" href="edit.css">
</head>
<body>
 <div class="form-container">
        <h2>Edit Book</h2>
        <form action="edit" method="post">
            <input type="hidden" name="id" value="<%= book.getId() %>">
            <label>Title:</label>
            <input type="text" name="tittle" value="<%= book.getTittle() %>" required>

            <label>Author:</label>
            <input type="text" name="author" value="<%= book.getAuthor() %>" required>

            <input type="submit" value="Update Book">
        </form>
        <a class="back-link" href="list">Back to Book List</a>
    </div>
</body>
</html>
