package com.controller;

import java.io.IOException;

import com.dao.BookDAO;
import java.util.List;
import com.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/list")
public class BookListServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		HttpSession session = request.getSession();
		
		if(session == null || session.getAttribute("username") == null) {
			response.sendRedirect("login.html");
			return;
		}
		
		List<Book> books = null;
		try {
			books = BookDAO.getAllBooks((String)session.getAttribute("username"));
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		request.setAttribute("books", books);
		request.getRequestDispatcher("home.jsp").forward(request, response);
	}
}
