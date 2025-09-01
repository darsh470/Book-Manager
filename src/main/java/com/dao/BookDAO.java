package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.model.Book;
import com.util.ConnectionGetter;

public class BookDAO {

	public static List<Book> getAllBooks(String username) throws ClassNotFoundException {
		List<Book> list = null;
		
		try (Connection con = ConnectionGetter.getConnection()) {
			list = new ArrayList<>();
		    String sql = "SELECT * FROM books WHERE user_name = ?";
		    PreparedStatement stmt = con.prepareStatement(sql);
		    stmt.setString(1, username);
		    ResultSet rs = stmt.executeQuery();

		    while (rs.next()){
		        Book b = new Book();
		        b.setId(rs.getInt("id"));
		        b.setTittle(rs.getString("tittle"));
		        b.setAuthor(rs.getString("author"));
		        b.setUsername(rs.getString("user_name"));
		        list.add(b);
		    }

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public static void addBook(Book book) throws ClassNotFoundException {
		try (Connection con = ConnectionGetter.getConnection()) {
			 String sql = "INSERT INTO books (tittle, author, user_name) VALUES (?, ?, ?)";
			 PreparedStatement stmt = con.prepareStatement(sql);
			 stmt.setString(1, book.getTittle());
			 stmt.setString(2, book.getAuthor());
			 stmt.setString(3, book.getUsername()); 
			 stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void deleteBook(int id) throws ClassNotFoundException {
		try (Connection con = ConnectionGetter.getConnection()) {
			String q = "delete from books where id = ?";
			PreparedStatement pstmt = con.prepareStatement(q);
			pstmt.setInt(1, id);
			pstmt.executeUpdate();

		}catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static Book getBookById(int id) throws ClassNotFoundException {
        try (Connection conn =ConnectionGetter.getConnection()) {
            String sql = "SELECT * FROM books WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Book(id, rs.getString("tittle"), rs.getString("author"), rs.getString("user_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

	public static void updateBook(Book book) throws ClassNotFoundException {
		try (Connection con = ConnectionGetter.getConnection()) {
			String q = "update books set tittle = ? , author = ? where id = ?";
			PreparedStatement pstmt = con.prepareStatement(q);
			pstmt.setString(1, book.getTittle());
			pstmt.setString(2, book.getAuthor());
			pstmt.setInt(3, book.getId());
			pstmt.executeUpdate();

		}catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static List<Book> searchBooks(String keyword, String userName) throws ClassNotFoundException {
	    List<Book> books = new ArrayList<>();

	    try (Connection con = ConnectionGetter.getConnection()) {
	        String q = "SELECT * FROM books WHERE (tittle LIKE ? OR author LIKE ?) AND user_name = ?";
	        PreparedStatement pstmt = con.prepareStatement(q);
	        String searchPattern = "%" + keyword + "%";
	        pstmt.setString(1, searchPattern);
	        pstmt.setString(2, searchPattern);
	        pstmt.setString(3, userName);

	        ResultSet rs = pstmt.executeQuery();

	        while (rs.next()) {
	            books.add(new Book(
	                rs.getInt("id"),
	                rs.getString("tittle"),
	                rs.getString("author"),
	                rs.getString("user_name")
	            ));
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return books;
	}

}
