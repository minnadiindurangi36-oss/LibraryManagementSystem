package model;

public class LibraryMember extends Person {

    private String memberId;

    public LibraryMember(String name, String email, String memberId) {
        super(name, email);
        this.memberId = memberId;
    }

    public String getMemberId() {
        return memberId;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Library Member");
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Member ID: " + memberId);
    }
}