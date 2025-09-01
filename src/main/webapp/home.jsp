<%@ page import="java.util.*, com.model.*"%>
<%
    List<Book> books = (List<Book>) request.getAttribute("books");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Manager</title>
<link rel="stylesheet" href="home.css">
</head>
<body>

<div class="container">	
<%
String username = (String) session.getAttribute("username");
if (username != null) {
%>
<div class="greeting">
    <span> Welcome, <strong><%= username %></strong>!</span>
</div>

<%
}
%>
		<h2>Book Manager</h2>

		<a href="addBook.jsp" class="add-btn">Add Book</a>

		<form action="search" method="get" class="search-bar">
			<input type="text" name="keyword" placeholder="ŸSearch Book">
			<button type="submit">Search</button>
		</form>

		<table>
			<thead>
				<tr>
					<th>Tittle</th>
					<th>Author</th>
					<th>Actions</th>
				</tr>
			</thead>
			<tbody>
				<%
            for (Book b : books) {
        %>
				<tr>
					<td><%= b.getTittle() %></td>
					<td><%= b.getAuthor() %></td>
					<td class="actions"><a href="edit?id=<%= b.getId() %>"
						class="edit-btn">Edit</a> <a href="delete?id=<%= b.getId() %>"
						class="delete-btn">Delete</a></td>
				</tr>
				<%
            }
        %>
			</tbody>
		</table>
	</div>
</body>
</html>
