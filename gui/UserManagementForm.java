
package gui;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserManagementForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JTable userTable;
    private DefaultTableModel tableModel;

    private UserDAO userDAO;

    public UserManagementForm() {

        userDAO = new UserDAO();

        setTitle("User Management");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 250));

        JLabel titleLabel = new JLabel("User Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(250, 20, 300, 35);
        panel.add(titleLabel);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(40, 85, 100, 25);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(140, 85, 180, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(350, 85, 100, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(450, 85, 180, 30);
        panel.add(passwordField);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setBounds(40, 135, 100, 25);
        panel.add(roleLabel);

        String[] roles = {"Admin", "Librarian", "Member"};

        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setBounds(140, 135, 180, 30);
        panel.add(roleComboBox);

        JButton addButton = new JButton("Add User");
        addButton.setBounds(350, 135, 120, 30);
        panel.add(addButton);

        JButton deleteButton = new JButton("Delete User");
        deleteButton.setBounds(490, 135, 120, 30);
        panel.add(deleteButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(630, 135, 90, 30);
        panel.add(refreshButton);

        String[] columns = {
            "User ID", "Username", "Role"
        };

        tableModel = new DefaultTableModel(columns, 0);
        userTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBounds(40, 200, 670, 280);
        panel.add(scrollPane);

        addButton.addActionListener(e -> addUser());
        deleteButton.addActionListener(e -> deleteUser());
        refreshButton.addActionListener(e -> loadUsers());

        loadUsers();

        add(panel);
    }

    private void addUser() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = roleComboBox.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter all details!");
            return;
        }

        User user = new User(0, username, password, role);

        boolean result = userDAO.addUser(user);

        if (result) {
            JOptionPane.showMessageDialog(this,
                    "User Added Successfully!");

            usernameField.setText("");
            passwordField.setText("");

            loadUsers();

        } else {
            JOptionPane.showMessageDialog(this,
                    "User Addition Failed!");
        }
    }

    private void loadUsers() {

        tableModel.setRowCount(0);

        List<User> users = userDAO.getAllUsers();

        for (User user : users) {

            Object[] row = {
                user.getUserId(),
                user.getUsername(),
                user.getRole()
            };

            tableModel.addRow(row);
        }
    }

    private void deleteUser() {

        int selectedRow = userTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a user!");
            return;
        }

        int userId = Integer.parseInt(
                tableModel.getValueAt(selectedRow, 0).toString()
        );

        boolean result = userDAO.deleteUser(userId);

        if (result) {
            JOptionPane.showMessageDialog(this,
                    "User Deleted Successfully!");
            loadUsers();

        } else {
            JOptionPane.showMessageDialog(this,
                    "User Deletion Failed!");
        }
    }
}
