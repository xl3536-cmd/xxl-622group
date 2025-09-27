package com.javacli.sql_controllers;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.javacli.ConnectionManager;
import com.javacli.oop_models.User;

/**
 * The `CreateUserController` class provides methods for creating new user
 * accounts in the database.
 */
public class CreateUserController {

    /**
     * Creates a new user account in the database.
     *
     * @param username  The username of the new user.
     * @param password  The password of the new user.
     * @param email     The email address of the new user.
     * @param firstname The first name of the new user.
     * @param lastname  The last name of the new user.
     * @return A `User` object representing the newly created user if the operation
     *         is successful, or `null` otherwise.
     */
    public static User createUser(String username, String password, String email, String firstname, String lastname) {
        String insertQuery = "INSERT INTO users (username, password, email, created_at, firstname, lastname) VALUES (?, ?, ?, ?, ?, ?)";
        String selectQuery = "SELECT * FROM users WHERE username = ?";

        // Insert a new user
        try (PreparedStatement insertStatement = ConnectionManager.getConnection().prepareStatement(insertQuery,
                Statement.RETURN_GENERATED_KEYS)) {
            insertStatement.setString(1, username);
            insertStatement.setString(2, password);
            insertStatement.setString(3, email);
            insertStatement.setTimestamp(4, new java.sql.Timestamp(System.currentTimeMillis()));
            insertStatement.setString(5, firstname);
            insertStatement.setString(6, lastname);

            int affectedRows = insertStatement.executeUpdate();

            if (affectedRows == 0) {
                return null; // Insert failed
            }

            // Get the user ID of the newly inserted user
            try (ResultSet generatedKeys = insertStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    String username_key = generatedKeys.getString(1);

                    // Fetch the newly created user
                    try (PreparedStatement selectStatement = ConnectionManager.getConnection()
                            .prepareStatement(selectQuery)) {
                        selectStatement.setString(1, username_key);
                        ResultSet resultSet = selectStatement.executeQuery();

                        if (resultSet.next()) {
                            LoginUserController.loggedInUsername = resultSet.getString("username");
                            return new User(
                                    resultSet.getString("username"),
                                    resultSet.getString("password"),
                                    resultSet.getString("email"),
                                    resultSet.getDate("created_at"),
                                    resultSet.getString("firstname"),
                                    resultSet.getString("lastname"),
                                    null,
                                    null,
                                    null, null);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Handle the exception appropriately
        }

        return null; // Insert and user retrieval failed
    }
}


