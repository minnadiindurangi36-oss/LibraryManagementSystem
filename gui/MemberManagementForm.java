package gui;

import model.Member;
import service.MemberService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class MemberManagementForm extends JFrame {

    private JTextField memberIdField;
    private JTextField fullNameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField addressField;

    private JComboBox<String> statusComboBox;

    private JTable memberTable;
    private DefaultTableModel tableModel;

    private MemberService memberService;

    public MemberManagementForm() {

        memberService = new MemberService();

        setTitle("Library Management System - Member Management");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 250));

        JLabel titleLabel = new JLabel("Member Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(330, 20, 300, 35);
        panel.add(titleLabel);

        JLabel idLabel = new JLabel("Member ID:");
        idLabel.setBounds(40, 90, 100, 25);
        panel.add(idLabel);

        memberIdField = new JTextField();
        memberIdField.setBounds(150, 90, 200, 30);
        panel.add(memberIdField);

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(40, 135, 100, 25);
        panel.add(nameLabel);

        fullNameField = new JTextField();
        fullNameField.setBounds(150, 135, 200, 30);
        panel.add(fullNameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 180, 100, 25);
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 180, 200, 30);
        panel.add(emailField);

        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(450, 90, 100, 25);
        panel.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(570, 90, 200, 30);
        panel.add(phoneField);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(450, 135, 100, 25);
        panel.add(addressLabel);

        addressField = new JTextField();
        addressField.setBounds(570, 135, 200, 30);
        panel.add(addressField);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(450, 180, 100, 25);
        panel.add(statusLabel);

        String[] statuses = {"Active", "Inactive"};

        statusComboBox = new JComboBox<>(statuses);
        statusComboBox.setBounds(570, 180, 200, 30);
        panel.add(statusComboBox);

        JButton addButton = new JButton("Add Member");
        addButton.setBounds(40, 240, 130, 35);
        panel.add(addButton);

        JButton updateButton = new JButton("Update Member");
        updateButton.setBounds(190, 240, 140, 35);
        panel.add(updateButton);

        JButton deleteButton = new JButton("Delete Member");
        deleteButton.setBounds(350, 240, 140, 35);
        panel.add(deleteButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(510, 240, 100, 35);
        panel.add(clearButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(630, 240, 100, 35);
        panel.add(refreshButton);

        String[] columns = {
            "Member ID",
            "Full Name",
            "Email",
            "Phone Number",
            "Address",
            "Registration Date",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0);
        memberTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(memberTable);
        scrollPane.setBounds(40, 300, 850, 220);
        panel.add(scrollPane);

        addButton.addActionListener(e -> addMember());
        updateButton.addActionListener(e -> updateMember());
        deleteButton.addActionListener(e -> deleteMember());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadMembers());

        memberTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && memberTable.getSelectedRow() != -1) {

                int row = memberTable.getSelectedRow();

                memberIdField.setText(tableModel.getValueAt(row, 0).toString());
                fullNameField.setText(tableModel.getValueAt(row, 1).toString());
                emailField.setText(java.util.Objects.toString(tableModel.getValueAt(row, 2), ""));
                phoneField.setText(tableModel.getValueAt(row, 3).toString());
                addressField.setText(tableModel.getValueAt(row, 4).toString());
                statusComboBox.setSelectedItem(tableModel.getValueAt(row, 6).toString());

                memberIdField.setEditable(false);
            }
        });

        add(panel);

        loadMembers();
    }

    private void addMember() {

        try {

            String memberId = memberIdField.getText().trim();
            String fullName = fullNameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String address = addressField.getText().trim();

            boolean active = statusComboBox.getSelectedItem().equals("Active");

            Member member = new Member(
                    memberId,
                    fullName,
                    email,
                    phone,
                    address,
                    LocalDate.now(),
                    active
            );

            boolean result = memberService.addMember(member);

            if (result) {

                JOptionPane.showMessageDialog(this,
                        "Member Added Successfully!");

                clearFields();
                loadMembers();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Failed to Add Member!");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    private void loadMembers() {

        tableModel.setRowCount(0);

        for (Member member : memberService.getAllMembers()) {

            Object[] row = {
                member.getMemberId(),
                member.getFullName(),
                member.getEmail(),
                member.getPhoneNumber(),
                member.getAddress(),
                member.getRegistrationDate(),
                member.isActive() ? "Active" : "Inactive"
            };

            tableModel.addRow(row);
        }
    }

    private void updateMember() {

        try {

            String memberId = memberIdField.getText().trim();

            if (memberId.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please select a member first!");
                return;
            }

            String fullName = fullNameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String address = addressField.getText().trim();

            boolean active = statusComboBox.getSelectedItem().equals("Active");

            Member member = new Member(
                    memberId,
                    fullName,
                    email,
                    phone,
                    address,
                    LocalDate.now(),
                    active
            );

            boolean result = memberService.updateMember(member);

            if (result) {

                JOptionPane.showMessageDialog(this,
                        "Member Updated Successfully!");

                clearFields();
                loadMembers();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Failed to Update Member!");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    private void deleteMember() {

        String memberId = memberIdField.getText().trim();

        if (memberId.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please select a member first!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this member?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            boolean result = memberService.deleteMember(memberId);

            if (result) {

                JOptionPane.showMessageDialog(this,
                        "Member Deleted Successfully!");

                clearFields();
                loadMembers();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Failed to Delete Member!\nThe member may have related records.");
            }
        }
    }

    private void clearFields() {

        memberIdField.setText("");
        fullNameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        addressField.setText("");

        statusComboBox.setSelectedIndex(0);

        memberIdField.setEditable(true);
        memberTable.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MemberManagementForm().setVisible(true);
        });
    }
}