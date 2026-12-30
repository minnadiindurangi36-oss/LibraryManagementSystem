package model;

public class LibraryStaff extends Person {

    private String staffId;

    public LibraryStaff(String name, String email, String staffId) {
        super(name, email);
        this.staffId = staffId;
    }

    public String getStaffId() {
        return staffId;
    }

    public void displayDetails() {
        System.out.println("Staff Name: " + getName());
        System.out.println("Staff ID: " + staffId);
    }

    public void displayDetails(boolean showEmail) {
        System.out.println("Staff Name: " + getName());
        System.out.println("Staff ID: " + staffId);

        if (showEmail) {
            System.out.println("Email: " + getEmail());
        }
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Library Staff");
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Staff ID: " + staffId);
    }
}