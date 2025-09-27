package com.javacli.sql_controllers;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import com.javacli.ConnectionManager;
import com.javacli.oop_models.User;

/**
 * The `LoginUserController` class provides methods for user authentication and
 * login time recording.
 */
public class LoginUserController {

    /**
     * The username of the currently logged-in user.
     */
    public static String loggedInUsername;

    /**
     * Authenticates a user based on the provided username and password.
     *
     * @param username The username of the user attempting to log in.
     * @param password The password of the user attempting to log in.
     * @return A `User` object representing the authenticated user if successful, or
     *         `null` if authentication fails.
     */
    public static User authenticateUser(String username, String password) {
        String query = "SELECT * FROM users WHERE username = ? AND password = ?";
        loggedInUsername = username;
        try (PreparedStatement preparedStatement = ConnectionManager.getConnection().prepareStatement(query)) {
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String userEmail = resultSet.getString("email");
                Date createdAt = resultSet.getDate("created_at");
                String firstName = resultSet.getString("firstname");
                String lastName = resultSet.getString("lastname");

                return new User(username, password, userEmail, createdAt, firstName, lastName, null, null, null, null);
            } else {
                // User not found
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
            return null;
        }
    }

    /**
     * Records the login time of a user.
     *
     * @param user The user whose login time is to be recorded.
     * @return `true` if the login time is recorded successfully, `false` otherwise.
     */
    public static boolean addNewLoginTime(User user) {
        String query = "INSERT INTO access_datetimes (username) VALUES (?)";
        try (PreparedStatement ps = ConnectionManager.getConnection().prepareStatement(query)) {
            ps.setString(1, user.getUsername());

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                System.out.println("Failed to record successfully.");
                return false;
            }
            System.out.println("Login recorded successfully");
            return true; // successfully recorded login
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception as needed.
        }
    }
}
