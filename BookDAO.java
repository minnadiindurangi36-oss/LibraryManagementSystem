package bookmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import librarymembermanagement.DBConnection;

public class BookDAO {

    // Add Book
    public boolean addBook(Book book) {

        String sql = "INSERT INTO books "
                + "(book_id, book_name, author, category, quantity, active) "
                + "VALUES (?, ?, ?, ?, ?, 1)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, book.getBookId());
            pst.setString(2, book.getBookName());
            pst.setString(3, book.getAuthor());
            pst.setString(4, book.getCategory());
            pst.setInt(5, book.getQuantity());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // View Books
    public ArrayList<Book> viewBooks() {

        ArrayList<Book> bookList = new ArrayList<>();

        String sql = "SELECT * FROM books WHERE active = 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Book book = new Book(
                        rs.getString("book_id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getInt("quantity")
                );

                bookList.add(book);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return bookList;
    }
    // Update Book
public boolean updateBook(Book book) {

    String sql = "UPDATE books SET book_name=?, "
            + "author=?, category=?, quantity=? "
            + "WHERE book_id=? AND active=1";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, book.getBookName());
        pst.setString(2, book.getAuthor());
        pst.setString(3, book.getCategory());
        pst.setInt(4, book.getQuantity());
        pst.setString(5, book.getBookId());

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println(e.getMessage());
        return false;
    }
}

// Deactivate Book
public boolean deactivateBook(String bookId) {

    String sql = "UPDATE books SET active=0 WHERE book_id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, bookId);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println(e.getMessage());
        return false;
    }
}
}