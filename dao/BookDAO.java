package dao;

import database.DBConnection;
import model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public boolean addBook(Book book) {

        String sql = "INSERT INTO books (book_id, book_name, author, category, quantity, status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getBookId());
            statement.setString(2, book.getBookName());
            statement.setString(3, book.getAuthor());
            statement.setString(4, book.getCategory());
            statement.setInt(5, book.getQuantity());
            statement.setString(6, book.getStatus());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Book book = new Book(
                        result.getString("book_id"),
                        result.getString("book_name"),
                        result.getString("author"),
                        result.getString("category"),
                        result.getInt("quantity"),
                        result.getString("status")
                );

                books.add(book);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return books;
    }

    public boolean updateBook(Book book) {

        String sql = "UPDATE books SET book_name = ?, author = ?, category = ?, quantity = ?, status = ? WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getBookName());
            statement.setString(2, book.getAuthor());
            statement.setString(3, book.getCategory());
            statement.setInt(4, book.getQuantity());
            statement.setString(5, book.getStatus());
            statement.setString(6, book.getBookId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean deleteBook(String bookId) {

        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, bookId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public Book getBookById(String bookId) {

        String sql = "SELECT * FROM books WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, bookId);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                return new Book(
                        result.getString("book_id"),
                        result.getString("book_name"),
                        result.getString("author"),
                        result.getString("category"),
                        result.getInt("quantity"),
                        result.getString("status")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public boolean decreaseQuantity(String bookId) {

        String sql = "UPDATE books SET quantity = quantity - 1 "
                + "WHERE book_id = ? AND quantity > 0";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, bookId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean increaseQuantity(String bookId) {

        String sql = "UPDATE books SET quantity = quantity + 1 "
                + "WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, bookId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}