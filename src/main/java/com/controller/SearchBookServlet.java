package com.controller;

import com.dao.BookDAO;
import com.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/search")
public class SearchBookServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        HttpSession session = request.getSession();
        String currentUser = (String) session.getAttribute("username"); 
        List<Book> books = null;

        try {
            books = BookDAO.searchBooks(keyword,currentUser);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        request.setAttribute("books", books);
        request.getRequestDispatcher("home.jsp").forward(request, response);
    }
}
