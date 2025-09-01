<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add New Book</title>
     <link rel="stylesheet" href="add.css">
</head>
<body>
    <div class="form-container">
        <h2>Add New Book</h2>
        <form action="add" method="post">
            <label>Title:</label>
            <input type="text" name="tittle" required>

            <label>Author:</label>
            <input type="text" name="author" required>

            <input type="submit" value="Add Book">
        </form>
        <a class="back-link" href="list">Back to Book List</a>
    </div>
</body>
</html>
