package org.example.controller;

import org.example.daointerface.BookDao;
import org.example.daointerface.ConnectionDAO;
import org.example.model.Books;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {

    public void saveBook(List<Books> bookList) {
        try {
            Connection con = ConnectionDAO.getConnection();

            for (Books b : bookList) {
                String sql = "INSERT INTO books (isbn, bookName) VALUES (?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, b.getIsbn());
                ps.setString(2, b.getBookName());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Books> getAllBooks() {
        List<Books> list = new ArrayList<>();
        try {
            Connection con = ConnectionDAO.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM books");

            while (rs.next()) {
                Books b = new Books();
                b.setIsbn(rs.getInt("isbn"));
                b.setBookName(rs.getString("bookName"));
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateBook(Books book, int id) {
        try {
            Connection con = ConnectionDAO.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE books SET isbn=?, bookName=? WHERE id=?"
            );

            ps.setInt(1, book.getIsbn());
            ps.setString(2, book.getBookName());
            ps.setInt(3, id);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteBook(int id) {
        try {
            Connection con = ConnectionDAO.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM books WHERE id=?"
            );

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}