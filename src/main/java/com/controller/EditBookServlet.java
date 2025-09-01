package com.controller;
import java.io.IOException;
import com.dao.BookDAO;
import com.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit")
public class EditBookServlet extends HttpServlet {
	
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Book book = null;
		try {
			book = BookDAO.getBookById(id);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}  
        request.setAttribute("book", book);
        request.getRequestDispatcher("editBook.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String tittle = request.getParameter("tittle");
        String author = request.getParameter("author");

        Book book = new Book();
        book.setId(id);
        book.setTittle(tittle);
        book.setAuthor(author);

        try {
			BookDAO.updateBook(book);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
        response.sendRedirect("list");
    }
}
