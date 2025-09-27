package com.javacli.process_managers;

import com.javacli.oop_models.User;
import com.javacli.sql_controllers.CreateUserController;
import com.javacli.sql_controllers.LoginUserController;

import java.util.Scanner;

/**
 * The `NewUserProcessor` class handles the process of creating a new user,
 * including
 * input prompts and user registration.
 */
public class NewUserProcessor {
    private static Scanner scanner = new Scanner(System.in);
    private static String newUsername;
    private static String newPassword;
    private static String newEmail;
    private static String newFirstname;
    private static String newLastname;

    /**
     * Prompts the user for input and returns the entered value.
     *
     * @param prompt The prompt message to display.
     * @return The user's input.
     */
    private static String getInput(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine();
            if (input != null && !input.isEmpty()) {
                System.out.println(String.format("Entered: %s\n", input));
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        } while (input == null || input.isEmpty());

        return input;
    }

    /**
     * Prompts the user for new user data, including username, password, email,
     * first name, and last name.
     */
    private static void getNewUserData() {
        newUsername = getInput("Enter your username: ");
        newPassword = getInput("Enter your password: ");
        newEmail = getInput("Enter your email: ");
        newFirstname = getInput("Enter your first name: ");
        newLastname = getInput("Enter your last name: ");
    }

    /**
     * Creates a new user by collecting and registering user information.
     *
     * @return The newly created user or `null` if registration fails.
     */
    public static User createUser() {
        System.out.println("#############################################");
        System.out.println("User Registration Form\n");

        getNewUserData();

        if (newUsername == null || newPassword == null || newEmail == null || newFirstname == null
                || newLastname == null) {
            return null;
        }

        System.out.println("Attempting to create a new user...");
        User newUser = CreateUserController.createUser(newUsername, newPassword, newEmail, newFirstname, newLastname);

        if (newUser == null) {
            return null;
        } else {
            System.out.println("New user created successfully...");
            LoginUserController.addNewLoginTime(newUser);
            return newUser;
        }
    }
}
