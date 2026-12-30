package util;

import service.UserService;

public class DuplicateUserTest {

    public static void main(String[] args) {

        UserService userService = new UserService();

        boolean result = userService.registerUser(
                "admin",
                "admin123",
                "Admin"
        );

        if (result) {
            System.out.println("User Registered Successfully!");
        } else {
            System.out.println("Registration Failed!");
        }
    }
}
