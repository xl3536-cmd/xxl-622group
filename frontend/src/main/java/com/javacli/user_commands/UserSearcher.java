package com.javacli.user_commands;

import java.util.Scanner;
import java.util.ArrayList;
import com.javacli.sql_controllers.UserSearchController;
import com.javacli.oop_models.User;

/**
 * The `UserSearcher` class provides a user-friendly interface for searching
 * users based on different criteria.
 */
public class UserSearcher {
    /**
     * Displays search options and retrieves user input to search for users based on
     * the specified criteria.
     *
     * @param scanner The scanner object for reading user input.
     * @return An ArrayList of User objects that match the search criteria.
     */
    public static ArrayList<User> search(Scanner scanner) {
        while (true) {
            searchPrompts();
            String input = scanner.nextLine();

            // Return to the previous menu
            if (input.equals("3")) {
                break;
            }

            // Parse command
            String command = switch (input) {
                case "1" -> "SELECT * FROM users WHERE username ILIKE ? ORDER BY username ASC";
                case "2" -> "SELECT * FROM users WHERE email ILIKE ? ORDER BY username ASC";
                default -> null;
            };

            // Process Command
            if (command == null) {
                System.out.println("Unknown command, try again.");
            } else {
                ArrayList<User> results = new ArrayList<User>();
                results = UserSearchController.search(command);
                return results;
            }
        }
        // Theoretically, this line of code never gets reached, but it
        // stops VSCode from throwing a hissy fit.
        return null;
    }

    /**
     * Displays the search options menu for users.
     */
    private static void searchPrompts() {
        System.out.println(
                """
                        ################################################################
                        #   Search for users based on the options below:               #
                        #                                                              #
                        #          1) Search by username                               #
                        #          2) Search by email address                          #
                        #          3) Back                                             #
                        ################################################################

                                """);
    }
}
