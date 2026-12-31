package service;

import dao.BookDAO;
import model.Book;

import java.util.List;

public class BookService {

    private BookDAO bookDAO = new BookDAO();

    public boolean addBook(Book book) {

        if (book.getBookId() == null || book.getBookId().trim().isEmpty()) {
            System.out.println("Book ID cannot be empty!");
            return false;
        }

        if (book.getBookName() == null || book.getBookName().trim().isEmpty()) {
            System.out.println("Book name cannot be empty!");
            return false;
        }

        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            System.out.println("Author cannot be empty!");
            return false;
        }

        if (book.getQuantity() < 0) {
            System.out.println("Quantity cannot be negative!");
            return false;
        }

        if (bookDAO.getBookById(book.getBookId()) != null) {
            System.out.println("Book ID already exists!");
            return false;
        }

        return bookDAO.addBook(book);
    }

    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }

    public boolean updateBook(Book book) {

        if (book.getBookId() == null || book.getBookId().trim().isEmpty()) {
            return false;
        }

        if (book.getBookName() == null || book.getBookName().trim().isEmpty()) {
            return false;
        }

        if (book.getQuantity() < 0) {
            return false;
        }

        return bookDAO.updateBook(book);
    }

    public boolean deleteBook(String bookId) {

        if (bookId == null || bookId.trim().isEmpty()) {
            return false;
        }

        return bookDAO.deleteBook(bookId);
    }

    public Book getBookById(String bookId) {

        if (bookId == null || bookId.trim().isEmpty()) {
            return null;
        }

        return bookDAO.getBookById(bookId);
    }
}