package util;

public class AccessTest {

    public static void main(String[] args) {

        try {

            AccessValidator.checkAdminAccess("Admin");

        } catch (UnauthorizedAccessException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }
}