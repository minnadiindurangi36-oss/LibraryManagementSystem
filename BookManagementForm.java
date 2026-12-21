package bookmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class BookManagementForm extends JFrame {

    private JTextField txtBookId, txtBookName;
    private JTextField txtAuthor, txtCategory, txtQuantity;

    private JTable bookTable;
    private DefaultTableModel tableModel;

    private BookDAO bookDAO = new BookDAO();

    public BookManagementForm() {

        setTitle("Book Management");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        txtBookId = new JTextField();
        txtBookName = new JTextField();
        txtAuthor = new JTextField();
        txtCategory = new JTextField();
        txtQuantity = new JTextField();

        inputPanel.add(new JLabel("Book ID:"));
        inputPanel.add(txtBookId);

        inputPanel.add(new JLabel("Book Name:"));
        inputPanel.add(txtBookName);

        inputPanel.add(new JLabel("Author:"));
        inputPanel.add(txtAuthor);

        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(txtCategory);

        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(txtQuantity);

        mainPanel.add(inputPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"Book ID", "Book Name", "Author",
                    "Category", "Quantity"}, 0);

        bookTable = new JTable(tableModel);

        mainPanel.add(new JScrollPane(bookTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton btnAdd = new JButton("Add Book");
        JButton btnView = new JButton("View Books");
        JButton btnUpdate = new JButton("Update Book");
        JButton btnDeactivate = new JButton("Deactivate Book");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDeactivate);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnAdd.addActionListener(e -> addBook());
        btnView.addActionListener(e -> loadBooks());
        btnUpdate.addActionListener(e -> updateBook());
        btnDeactivate.addActionListener(e -> deactivateBook());

        bookTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFields();
            }
        });
    }

    private void addBook() {

        try {
            String id = txtBookId.getText().trim();
            String name = txtBookName.getText().trim();
            String author = txtAuthor.getText().trim();
            String category = txtCategory.getText().trim();
            String quantityText = txtQuantity.getText().trim();

            if (id.isEmpty() || name.isEmpty() || author.isEmpty()
                    || category.isEmpty() || quantityText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            int quantity = Integer.parseInt(quantityText);

            if (quantity < 0) {
                JOptionPane.showMessageDialog(this,
                        "Quantity cannot be negative!");
                return;
            }

            Book book = new Book(id, name, author, category, quantity);

            if (bookDAO.addBook(book)) {
                JOptionPane.showMessageDialog(this,
                        "Book Added Successfully!");
                clearFields();
                loadBooks();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Unable to add book. Check Book ID!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Quantity must be a number!");
        }
    }

    private void loadBooks() {

        tableModel.setRowCount(0);

        ArrayList<Book> books = bookDAO.viewBooks();

        for (Book book : books) {
            tableModel.addRow(new Object[]{
                book.getBookId(),
                book.getBookName(),
                book.getAuthor(),
                book.getCategory(),
                book.getQuantity()
            });
        }
    }

    private void updateBook() {

        try {
            String id = txtBookId.getText().trim();
            String name = txtBookName.getText().trim();
            String author = txtAuthor.getText().trim();
            String category = txtCategory.getText().trim();
            String quantityText = txtQuantity.getText().trim();

            if (id.isEmpty() || name.isEmpty() || author.isEmpty()
                    || category.isEmpty() || quantityText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            int quantity = Integer.parseInt(quantityText);

            if (quantity < 0) {
                JOptionPane.showMessageDialog(this,
                        "Quantity cannot be negative!");
                return;
            }

            Book book = new Book(id, name, author, category, quantity);

            if (bookDAO.updateBook(book)) {
                JOptionPane.showMessageDialog(this,
                        "Book Updated Successfully!");
                clearFields();
                loadBooks();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Book not found or update failed!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Quantity must be a number!");
        }
    }

    private void deactivateBook() {

        String id = txtBookId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter or select a Book ID!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to deactivate this book?",
                "Confirm Deactivation",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            if (bookDAO.deactivateBook(id)) {
                JOptionPane.showMessageDialog(this,
                        "Book Deactivated Successfully!");
                clearFields();
                loadBooks();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Book not found or deactivation failed!");
            }
        }
    }

    private void fillFields() {

        int row = bookTable.getSelectedRow();

        if (row >= 0) {
            txtBookId.setText(tableModel.getValueAt(row, 0).toString());
            txtBookName.setText(tableModel.getValueAt(row, 1).toString());
            txtAuthor.setText(tableModel.getValueAt(row, 2).toString());
            txtCategory.setText(tableModel.getValueAt(row, 3).toString());
            txtQuantity.setText(tableModel.getValueAt(row, 4).toString());
        }
    }

    private void clearFields() {

        txtBookId.setText("");
        txtBookName.setText("");
        txtAuthor.setText("");
        txtCategory.setText("");
        txtQuantity.setText("");

        bookTable.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new BookManagementForm().setVisible(true);
        });
    }
}