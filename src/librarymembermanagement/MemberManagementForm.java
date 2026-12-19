/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package librarymembermanagement;

/**
 *
 * @author Administrator
 */
public class MemberManagementForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MemberManagementForm.class.getName());

    /**
     * Creates new form MemberManagementForm
     */
    public MemberManagementForm() {
        initComponents();
        loadMembers();
    }

    
private void loadMembers() {

    javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel)
        tblMembers.getModel();

    model.setRowCount(0);

    String sql = "SELECT * FROM members";

    try (java.sql.Connection con = DBConnection.getConnection();
         java.sql.PreparedStatement pst = con.prepareStatement(sql);
         java.sql.ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {

            model.addRow(new Object[]{
                rs.getString("member_id"),
                rs.getString("full_name"),
                rs.getString("phone_number"),
                rs.getString("email"),
                rs.getString("address"),
                rs.getDate("registration_date"),
                rs.getBoolean("active") ? "Active" : "Inactive"
            });
        }

    } catch (java.sql.SQLException e) {

        javax.swing.JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtMemberId = new javax.swing.JTextField();
        txtFullName = new javax.swing.JTextField();
        txtPhoneNumber = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtAddress = new javax.swing.JTextField();
        txtRegistrationDate = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDeactivate = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMembers = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setText("Library Member Management");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("Member ID");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("Full Name");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Phone Number");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Email");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setText("Address");

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setText("Registration Date");

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnDeactivate.setText("DEACTIVATE");
        btnDeactivate.addActionListener(this::btnDeactivateActionPerformed);

        btnClear.setText("CLEAR");
        btnClear.addActionListener(this::btnClearActionPerformed);

        tblMembers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Member ID", "Full Name", "Phone Number", "Email", "Address", "Registration Date", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblMembers.setColumnSelectionAllowed(true);
        tblMembers.getTableHeader().setReorderingAllowed(false);
        tblMembers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMembersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblMembers);
        tblMembers.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(125, 125, 125))
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(131, 131, 131)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtMemberId, javax.swing.GroupLayout.DEFAULT_SIZE, 206, Short.MAX_VALUE)
                                    .addComponent(txtFullName)
                                    .addComponent(txtPhoneNumber)
                                    .addComponent(txtEmail)
                                    .addComponent(txtAddress)
                                    .addComponent(txtRegistrationDate)))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnDeactivate, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnClear, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)))))
                .addGap(61, 61, 61))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMemberId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(txtRegistrationDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(btnUpdate)
                    .addComponent(btnDeactivate)
                    .addComponent(btnClear))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(229, 229, 229))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        
String memberId = txtMemberId.getText().trim();
String fullName = txtFullName.getText().trim();
String phoneNumber = txtPhoneNumber.getText().trim();
String email = txtEmail.getText().trim();
String address = txtAddress.getText().trim();
String registrationDate = txtRegistrationDate.getText().trim();

if (memberId.isEmpty() || fullName.isEmpty()
        || phoneNumber.isEmpty()
        || registrationDate.isEmpty()) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Please fill all required fields!");
    return;
}


if (!phoneNumber.matches("0[0-9]{9}")) {
    javax.swing.JOptionPane.showMessageDialog(this,
            "Enter a valid 10-digit phone number!");
    return;
}

if (!email.isEmpty() &&
        !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Enter a valid email address!");
    return;
}

String sql = "INSERT INTO members "
        + "(member_id, full_name, phone_number, email, "
        + "address, registration_date, active) "
        + "VALUES (?, ?, ?, ?, ?, ?, TRUE)";

try (java.sql.Connection con = DBConnection.getConnection();
     java.sql.PreparedStatement pst = con.prepareStatement(sql)) {

    pst.setString(1, memberId);
    pst.setString(2, fullName);
    pst.setString(3, phoneNumber);
    pst.setString(4, email);
    pst.setString(5, address);
    pst.setDate(6, java.sql.Date.valueOf(registrationDate));

    pst.executeUpdate();
    loadMembers();

    javax.swing.JOptionPane.showMessageDialog(this,
            "Member Added Successfully!");

} catch (IllegalArgumentException e) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Enter date as YYYY-MM-DD!");

} catch (java.sql.SQLException e) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Error: " + e.getMessage());
}

    }//GEN-LAST:event_btnAddActionPerformed

    private void tblMembersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMembersMouseClicked
        
int row = tblMembers.getSelectedRow();

if (row != -1) {

    txtMemberId.setText(
        tblMembers.getValueAt(row, 0).toString());

    txtFullName.setText(
        tblMembers.getValueAt(row, 1).toString());

    txtPhoneNumber.setText(
        tblMembers.getValueAt(row, 2).toString());

    txtEmail.setText(
        java.util.Objects.toString(
            tblMembers.getValueAt(row, 3), ""));

    txtAddress.setText(
        java.util.Objects.toString(
            tblMembers.getValueAt(row, 4), ""));

    txtRegistrationDate.setText(
        tblMembers.getValueAt(row, 5).toString());
}

    }//GEN-LAST:event_tblMembersMouseClicked

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        
int row = tblMembers.getSelectedRow();

if (row == -1) {
    javax.swing.JOptionPane.showMessageDialog(this,
            "Please select a member to update!");
    return;
}

String memberId = tblMembers.getValueAt(row, 0).toString();
String fullName = txtFullName.getText().trim();
String phoneNumber = txtPhoneNumber.getText().trim();
String email = txtEmail.getText().trim();
String address = txtAddress.getText().trim();
String registrationDate = txtRegistrationDate.getText().trim();

if (fullName.isEmpty() || phoneNumber.isEmpty()
        || registrationDate.isEmpty()) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Please fill all required fields!");
    return;
}

if (!phoneNumber.matches("0[0-9]{9}")) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Enter a valid 10-digit phone number!");
    return;
}

if (!email.isEmpty() &&
        !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Enter a valid email address!");
    return;
}

String sql = "UPDATE members SET full_name=?, "
        + "phone_number=?, email=?, address=?, "
        + "registration_date=? WHERE member_id=?";

try (java.sql.Connection con = DBConnection.getConnection();
     java.sql.PreparedStatement pst = con.prepareStatement(sql)) {

    Member member = new Member(memberId, fullName,
        phoneNumber, email, address,
        java.time.LocalDate.parse(registrationDate));

    pst.setString(1, member.getFullName());
    pst.setString(2, member.getPhoneNumber());
    pst.setString(3, member.getEmail());
    pst.setString(4, member.getAddress());
    pst.setDate(5, java.sql.Date.valueOf(
            member.getRegistrationDate()));
    pst.setString(6, member.getMemberId());

    int updated = pst.executeUpdate();

    if (updated > 0) {
        loadMembers();

        javax.swing.JOptionPane.showMessageDialog(this,
                "Member Updated Successfully!");

    } else {
        javax.swing.JOptionPane.showMessageDialog(this,
                "Member not found or no changes made!");
    }

} catch (java.time.format.DateTimeParseException |
         IllegalArgumentException e) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Enter a valid date as YYYY-MM-DD!");

} catch (java.sql.SQLException e) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Error: " + e.getMessage());
}

    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeactivateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeactivateActionPerformed
        
int row = tblMembers.getSelectedRow();

if (row == -1) {
    javax.swing.JOptionPane.showMessageDialog(this,
            "Please select a member to deactivate!");
    return;
}

String memberId = tblMembers.getValueAt(row, 0).toString();

int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to deactivate this member?",
        "Confirm Deactivation",
        javax.swing.JOptionPane.YES_NO_OPTION);

if (confirm != javax.swing.JOptionPane.YES_OPTION) {
    return;
}

String sql = "UPDATE members SET active=FALSE "
        + "WHERE member_id=? AND active=TRUE";

try (java.sql.Connection con = DBConnection.getConnection();
     java.sql.PreparedStatement pst = con.prepareStatement(sql)) {

    pst.setString(1, memberId);

    int updated = pst.executeUpdate();

    if (updated > 0) {

        loadMembers();

        javax.swing.JOptionPane.showMessageDialog(this,
                "Member Deactivated Successfully!");

    } else {

        javax.swing.JOptionPane.showMessageDialog(this,
                "Member already inactive or not found!");
    }

} catch (java.sql.SQLException e) {

    javax.swing.JOptionPane.showMessageDialog(this,
            "Error: " + e.getMessage());
}

    }//GEN-LAST:event_btnDeactivateActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        
txtMemberId.setText("");
txtFullName.setText("");
txtPhoneNumber.setText("");
txtEmail.setText("");
txtAddress.setText("");
txtRegistrationDate.setText("");

tblMembers.clearSelection();

txtMemberId.requestFocusInWindow();

    }//GEN-LAST:event_btnClearActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MemberManagementForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDeactivate;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblMembers;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtMemberId;
    private javax.swing.JTextField txtPhoneNumber;
    private javax.swing.JTextField txtRegistrationDate;
    // End of variables declaration//GEN-END:variables
}
