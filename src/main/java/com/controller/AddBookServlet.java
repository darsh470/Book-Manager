package com.controller;

import java.io.IOException;

import com.dao.BookDAO;
import com.model.Book;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/add")
public class AddBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
    	HttpSession session = request.getSession();
    	String username = (String) session.getAttribute("username");

    	Book book = new Book();
    	book.setTittle(request.getParameter("tittle"));
    	book.setAuthor(request.getParameter("author"));
    	book.setUsername(username);

    	try {
			BookDAO.addBook(book);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
        response.sendRedirect("list");
    }
}

