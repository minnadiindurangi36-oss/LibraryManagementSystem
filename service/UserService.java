package service;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    public boolean registerUser(String username, String password, String role) {

        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username cannot be empty!");
            return false;
        }

        username = username.trim();

        if (password == null || password.length() < 6) {
            System.out.println("Password must contain at least 6 characters!");
            return false;
        }

        if (role == null ||
            (!role.equals("Admin") &&
            !role.equals("Librarian") &&
            !role.equals("Member"))) {
            System.out.println("Invalid user role!");
            return false;
        }

        if (userDAO.getUserByUsername(username) != null) {
            System.out.println("Username already exists!");
            return false;
        }

        User user = new User(0, username, password, role);

        return userDAO.addUser(user);
    }

    public User loginUser(String username, String password) {

        if (username == null || password == null) {
            return null;
        }

        username = username.trim();

        User user = userDAO.getUserByUsername(username);

        if (user != null) {

            String hashedPassword = PasswordUtil.hashPassword(password);

            if (user.getPassword().equals(hashedPassword)) {
                return user;
            }
        }

        return null;
    }
}
