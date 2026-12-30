
package gui;

import model.User;

import javax.swing.*;
import java.awt.*;

public class DashboardForm extends JFrame {

    private User user;

    public DashboardForm(User user) {

        this.user = user;

        setTitle("Library Management System - Dashboard");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 250));

        JLabel titleLabel = new JLabel("Library Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(120, 30, 400, 35);
        panel.add(titleLabel);

        JLabel welcomeLabel = new JLabel("Welcome, " + user.getUsername());
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setBounds(50, 100, 300, 30);
        panel.add(welcomeLabel);

        JLabel roleLabel = new JLabel("Your Role: " + user.getRole());
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        roleLabel.setBounds(50, 140, 300, 25);
        panel.add(roleLabel);

        String[] buttons;

        if (user.getRole().equals("Admin")) {

            buttons = new String[]{
                "Manage Users",
                "Manage Books",
                "Manage Members",
                "Issue / Return Books",
                "Fine Management",
                "Reservations",
                "Reports",
                "Notifications"
            };

        } else if (user.getRole().equals("Librarian")) {

            buttons = new String[]{
                "Manage Books",
                "Manage Members",
                "Issue / Return Books",
                "Reservations"
            };

        } else {

            buttons = new String[]{
                "Search Books",
                "My Issues",
                "My Reservations",
                "My Notifications"
            };
        }

        int y = 200;

        for (String buttonName : buttons) {

            JButton button = new JButton(buttonName);
            button.setBounds(180, y, 240, 35);
            panel.add(button);

            button.addActionListener(e -> {

    if (buttonName.equals("Manage Users")) {

        new UserManagementForm().setVisible(true);

    }else if (buttonName.equals("Search Books")) {

        new BookSearchForm().setVisible(true);

    }else if (buttonName.equals("My Issues")) {

        new MyIssuesForm(user).setVisible(true);

    }else if (buttonName.equals("My Reservations")) {

        new MyReservationsForm(user).setVisible(true);

    }else if (buttonName.equals("My Notifications")) {

        new MyNotificationsForm(user).setVisible(true);

    } else if (buttonName.equals("Manage Books")) {

        new BookManagementForm().setVisible(true);

    } else if (buttonName.equals("Manage Members")) {

        new MemberManagementForm().setVisible(true);

    } else if (buttonName.equals("Issue / Return Books")) {

        new IssueReturnForm().setVisible(true);

    } else if (buttonName.equals("Fine Management")) {

        new FineManagementForm().setVisible(true);

    } else if (buttonName.equals("Reservations")) {

        new ReservationManagementForm().setVisible(true);

    } else if (buttonName.equals("Notifications")) {

        new NotificationManagementForm().setVisible(true);

    } else if (buttonName.equals("Reports")) {

        new ReportManagementForm().setVisible(true);

    } else {

        JOptionPane.showMessageDialog(this,
                buttonName + " feature will be added next.");

    }
});

            y += 45;
        }

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(220, 570, 150, 30);
        panel.add(logoutButton);

        logoutButton.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        add(panel);
    }
}
