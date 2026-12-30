
package gui;

import service.UserService;

import javax.swing.*;
import java.awt.*;

public class RegisterForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton registerButton;

    private UserService userService;

    public RegisterForm() {

        userService = new UserService();

        setTitle("Library Management System - Registration");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 250));

        JLabel titleLabel = new JLabel("User Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBounds(120, 30, 250, 35);
        panel.add(titleLabel);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(60, 100, 100, 25);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(170, 100, 200, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(60, 150, 100, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(170, 150, 200, 30);
        panel.add(passwordField);

        JLabel roleLabel = new JLabel("User Role:");
        roleLabel.setBounds(60, 200, 100, 25);
        panel.add(roleLabel);

        JLabel memberRoleLabel = new JLabel("Member");
        memberRoleLabel.setBounds(170, 200, 200, 30);
        panel.add(memberRoleLabel);

        registerButton = new JButton("Register");
        registerButton.setBounds(170, 260, 120, 35);
        panel.add(registerButton);

        registerButton.addActionListener(e -> register());

        add(panel);
    }

    private void register() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        boolean result = userService.registerUser(
                username, password, "Member"
        );

        if (result) {

            JOptionPane.showMessageDialog(this,
                    "User Registered Successfully!");

            usernameField.setText("");
            passwordField.setText("");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Registration Failed!\nPlease check your details.");

        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new RegisterForm().setVisible(true);
        });
    }
}
