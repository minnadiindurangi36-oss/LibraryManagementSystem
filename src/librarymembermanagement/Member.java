
package librarymembermanagement;

import java.time.LocalDate;

public class Member {

    private String memberId;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String address;
    private LocalDate registrationDate;
    private boolean active;

    // Constructor
    public Member(String memberId, String fullName,
              String phoneNumber, String email,
              String address, LocalDate registrationDate)
    {

    this.memberId = memberId;
    this.fullName = fullName;
    this.phoneNumber = phoneNumber;
    this.email = email;
    this.address = address;
    this.registrationDate = registrationDate;
    this.active = true;
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public boolean isActive() {
        return active;
    }

    // Setters
    
    public void setRegistrationDate(LocalDate registrationDate) {
    this.registrationDate = registrationDate;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
