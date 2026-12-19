
package librarymembermanagement;

public class LibraryMemberManagement {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {

            MemberManagementForm form =
                    new MemberManagementForm();

            form.setLocationRelativeTo(null);
            form.setVisible(true);

        });
    }
}
