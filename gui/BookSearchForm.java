package gui;

import database.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookSearchForm extends JFrame {

    private JTextField searchField;
    private JTable bookTable;
    private DefaultTableModel tableModel;

    public BookSearchForm() {

        setTitle("Book Search");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 250));

        JLabel titleLabel = new JLabel("Search Books");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(280, 20, 250, 35);
        panel.add(titleLabel);

        JLabel searchLabel = new JLabel("Book Name / Author / Category:");
        searchLabel.setBounds(40, 90, 220, 30);
        panel.add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(260, 90, 250, 30);
        panel.add(searchField);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(530, 90, 100, 30);
        panel.add(searchButton);

        JButton refreshButton = new JButton("Show All");
        refreshButton.setBounds(640, 90, 80, 30);
        panel.add(refreshButton);

        String[] columns = {
            "Book ID", "Book Name", "Author",
            "Category", "Quantity", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0);
        bookTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBounds(30, 150, 680, 280);
        panel.add(scrollPane);

        searchButton.addActionListener(e -> searchBooks());

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadAllBooks();
        });

        loadAllBooks();

        add(panel);
    }

    private void loadAllBooks() {

        searchBooksFromDatabase("");
    }

    private void searchBooks() {

        String keyword = searchField.getText().trim();

        searchBooksFromDatabase(keyword);
    }

    private void searchBooksFromDatabase(String keyword) {

        tableModel.setRowCount(0);

        String sql = "SELECT * FROM books WHERE "
                + "book_name LIKE ? OR author LIKE ? OR category LIKE ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            String searchValue = "%" + keyword + "%";

            statement.setString(1, searchValue);
            statement.setString(2, searchValue);
            statement.setString(3, searchValue);

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                Object[] row = {
                    result.getString("book_id"),
                    result.getString("book_name"),
                    result.getString("author"),
                    result.getString("category"),
                    result.getInt("quantity"),
                    result.getString("status")
                };

                tableModel.addRow(row);
            }

            if (tableModel.getRowCount() == 0) {

                JOptionPane.showMessageDialog(this,
                        "No books found!");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Book Search Failed!\n" + e.getMessage());
        }
    }
}