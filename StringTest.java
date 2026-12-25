package util;

import service.UserService;

public class StringTest {

    public static void main(String[] args) {

        UserService userService = new UserService();

        boolean result = userService.registerUser(
                "  testuser  ",
                "test123",
                "Member"
        );

        if (result) {
            System.out.println("User Registered Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}