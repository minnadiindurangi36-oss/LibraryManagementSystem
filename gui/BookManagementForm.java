package gui;

import model.Book;
import service.BookService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BookManagementForm extends JFrame {

    private JTextField bookIdField;
    private JTextField bookNameField;
    private JTextField authorField;
    private JTextField categoryField;
    private JTextField quantityField;

    private JComboBox<String> statusComboBox;

    private JTable bookTable;
    private DefaultTableModel tableModel;

    private BookService bookService;

    public BookManagementForm() {

        bookService = new BookService();

        setTitle("Library Management System - Book Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 250));

        JLabel titleLabel = new JLabel("Book Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(340, 20, 300, 35);
        panel.add(titleLabel);

        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setBounds(40, 90, 100, 25);
        panel.add(idLabel);

        bookIdField = new JTextField();
        bookIdField.setBounds(140, 90, 200, 30);
        panel.add(bookIdField);

        JLabel nameLabel = new JLabel("Book Name:");
        nameLabel.setBounds(40, 135, 100, 25);
        panel.add(nameLabel);

        bookNameField = new JTextField();
        bookNameField.setBounds(140, 135, 200, 30);
        panel.add(bookNameField);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(40, 180, 100, 25);
        panel.add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(140, 180, 200, 30);
        panel.add(authorField);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(450, 90, 100, 25);
        panel.add(categoryLabel);

        categoryField = new JTextField();
        categoryField.setBounds(550, 90, 200, 30);
        panel.add(categoryField);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(450, 135, 100, 25);
        panel.add(quantityLabel);

        quantityField = new JTextField();
        quantityField.setBounds(550, 135, 200, 30);
        panel.add(quantityField);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(450, 180, 100, 25);
        panel.add(statusLabel);

        String[] statuses = {"Available", "Unavailable"};

        statusComboBox = new JComboBox<>(statuses);
        statusComboBox.setBounds(550, 180, 200, 30);
        panel.add(statusComboBox);

        JButton addButton = new JButton("Add Book");
        addButton.setBounds(40, 240, 120, 35);
        panel.add(addButton);

        JButton updateButton = new JButton("Update Book");
        updateButton.setBounds(180, 240, 120, 35);
        panel.add(updateButton);

        JButton deleteButton = new JButton("Delete Book");
        deleteButton.setBounds(320, 240, 120, 35);
        panel.add(deleteButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(460, 240, 120, 35);
        panel.add(clearButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(600, 240, 120, 35);
        panel.add(refreshButton);

        String[] columns = {
            "Book ID", "Book Name", "Author",
            "Category", "Quantity", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0);
        bookTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBounds(40, 300, 800, 220);
        panel.add(scrollPane);

        addButton.addActionListener(e -> addBook());
        updateButton.addActionListener(e -> updateBook());
        deleteButton.addActionListener(e -> deleteBook());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadBooks());

        bookTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && bookTable.getSelectedRow() != -1) {

                int row = bookTable.getSelectedRow();

                bookIdField.setText(tableModel.getValueAt(row, 0).toString());
                bookNameField.setText(tableModel.getValueAt(row, 1).toString());
                authorField.setText(tableModel.getValueAt(row, 2).toString());
                categoryField.setText(tableModel.getValueAt(row, 3).toString());
                quantityField.setText(tableModel.getValueAt(row, 4).toString());
                statusComboBox.setSelectedItem(tableModel.getValueAt(row, 5).toString());

                bookIdField.setEditable(false);
            }
        });

        add(panel);

        loadBooks();
    }

    private void addBook() {

        try {

            String bookId = bookIdField.getText().trim();
            String bookName = bookNameField.getText().trim();
            String author = authorField.getText().trim();
            String category = categoryField.getText().trim();
            int quantity = Integer.parseInt(quantityField.getText().trim());
            String status = statusComboBox.getSelectedItem().toString();

            Book book = new Book(
                    bookId, bookName, author,
                    category, quantity, status
            );

            boolean result = bookService.addBook(book);

            if (result) {

                JOptionPane.showMessageDialog(this, "Book Added Successfully!");
                clearFields();
                loadBooks();

            } else {

                JOptionPane.showMessageDialog(this, "Failed to Add Book!");

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Please enter a valid quantity!");

        }
    }

    private void loadBooks() {

        tableModel.setRowCount(0);

        for (Book book : bookService.getAllBooks()) {

            Object[] row = {
                book.getBookId(),
                book.getBookName(),
                book.getAuthor(),
                book.getCategory(),
                book.getQuantity(),
                book.getStatus()
            };

            tableModel.addRow(row);
        }
    }

    private void updateBook() {

        try {

            String bookId = bookIdField.getText().trim();
            String bookName = bookNameField.getText().trim();
            String author = authorField.getText().trim();
            String category = categoryField.getText().trim();
            int quantity = Integer.parseInt(quantityField.getText().trim());
            String status = statusComboBox.getSelectedItem().toString();

            Book book = new Book(
                    bookId, bookName, author,
                    category, quantity, status
            );

            boolean result = bookService.updateBook(book);

            if (result) {

                JOptionPane.showMessageDialog(this, "Book Updated Successfully!");
                clearFields();
                loadBooks();

            } else {

                JOptionPane.showMessageDialog(this, "Failed to Update Book!");

            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "Please enter a valid quantity!");

        }
    }

    private void deleteBook() {

        String bookId = bookIdField.getText().trim();

        if (bookId.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please select a book first!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this book?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            boolean result = bookService.deleteBook(bookId);

            if (result) {

                JOptionPane.showMessageDialog(this, "Book Deleted Successfully!");
                clearFields();
                loadBooks();

            } else {

                JOptionPane.showMessageDialog(this, "Failed to Delete Book!");

            }
        }
    }

    private void clearFields() {

        bookIdField.setText("");
        bookNameField.setText("");
        authorField.setText("");
        categoryField.setText("");
        quantityField.setText("");

        statusComboBox.setSelectedIndex(0);

        bookIdField.setEditable(true);
        bookTable.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new BookManagementForm().setVisible(true);
        });
    }
}