
package dao;

import database.DBConnection;
import model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.PasswordUtil;

public class UserDAO {

    public boolean addUser(User user) {

        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, user.getUsername());
            statement.setString(2, PasswordUtil.hashPassword(user.getPassword()));
            statement.setString(3, user.getRole());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public User getUserByUsername(String username) {

        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);

            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return new User(
                    result.getInt("user_id"),
                    result.getString("username"),
                    result.getString("password"),
                    result.getString("role")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }
public java.util.List<User> getAllUsers() {

    java.util.List<User> users = new java.util.ArrayList<>();

    String sql = "SELECT * FROM users";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet result = statement.executeQuery()) {

        while (result.next()) {

            User user = new User(
                result.getInt("user_id"),
                result.getString("username"),
                result.getString("password"),
                result.getString("role")
            );

            users.add(user);
        }

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }

    return users;
}

public boolean deleteUser(int userId) {

    String sql = "DELETE FROM users WHERE user_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, userId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println(e.getMessage());
        return false;
    }
}
}
