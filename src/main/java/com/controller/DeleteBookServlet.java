package com.controller;

import java.io.IOException;

import com.dao.BookDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class DeleteBookServlet extends HttpServlet{
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		try {
			BookDAO.deleteBook(id);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		response.sendRedirect("list");
	}
}
