package dao;

import db_bai3.DBUtility;
import entity.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    public boolean addBook(Book book) {
        boolean flag = false;
        Connection con = DBUtility.openConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = con.prepareStatement("INSERT INTO books(book_title, book_author, book_published_year, book_price) VALUES(?,?,?,?)");
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPublishedYear());
            pstmt.setDouble(4, book.getPrice());
            pstmt.execute();
            flag = true;
        } catch(SQLException e) {
            e.printStackTrace();
        } finally{
            DBUtility.closeConnection(null, pstmt, con);
        }
        return flag;
    }
    public List<Book> listAllBooks() {
        List<Book> list = new ArrayList<>();
        Connection con = DBUtility.openConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            pstmt = con.prepareStatement("SELECT * FROM books");
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("book_title"));
                book.setAuthor(rs.getString("book_author"));
                book.setPublishedYear(rs.getInt("book_published_year"));
                book.setPrice(rs.getDouble("book_price"));
                list.add(book);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtility.closeConnection(rs,pstmt,con);
        }
        return list;
    }
    public boolean updateBook(int id, Book book) {
        boolean flag = false;
        Connection con = DBUtility.openConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = con.prepareStatement("UPDATE books SET book_title =?, book_author =?, book_published_year=?, book_price=? WHERE id=?");
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPublishedYear());
            pstmt.setDouble(4, book.getPrice());
            pstmt.setInt(5, id);
            int row = pstmt.executeUpdate();
            if(row > 0) {
                flag = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtility.closeConnection(null,pstmt,con);
        }
        return flag;
    }
    public boolean deleteBook(int id) {
        boolean flag = false;
        Connection con = DBUtility.openConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = con.prepareStatement("DELETE FROM books WHERE id=?");
            pstmt.setInt(1, id);
            int row = pstmt.executeUpdate();
            if(row > 0) {
                flag = true;
            }
        } catch(SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtility.closeConnection(null, pstmt, con);
        }
        return flag;
    }
    public List<Book> findBooksByAuthor(String author) {
        List<Book> list = new ArrayList<>();
        Connection con = DBUtility.openConnection();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            pstmt = con.prepareStatement("SELECT * FROM books WHERE book_author LIKE ?");
            pstmt.setString(1, "%" + author + "%");
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("book_title"));
                book.setAuthor(rs.getString("book_author"));
                book.setPublishedYear(rs.getInt("book_published_year"));
                book.setPrice(rs.getDouble("book_price"));
                list.add(book);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }
        return list;
    }
}
