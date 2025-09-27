package com.javacli.user_commands;

import java.util.Scanner;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.javacli.ConnectionManager;
import com.javacli.sql_controllers.LoginUserController;

/**
 * The `UnfollowUsersCommand` class allows users to view and unfollow other
 * users they are currently following.
 * Users can see a list of users they follow and choose to unfollow a specific
 * user.
 */
public class UnfollowUsersCommand implements UserCommand {
    /**
     * Displays a list of users that the current user is following and allows them
     * to unfollow selected users.
     *
     * @param scanner The scanner object for reading user input.
     */
    public void process(Scanner scanner) {
        String currentUsername = LoginUserController.loggedInUsername;
        ArrayList<String> following = new ArrayList<String>();
        String command = "SELECT * FROM follows WHERE username = ?";
        try (PreparedStatement findFollowed = ConnectionManager.getConnection().prepareStatement(command)) {
            findFollowed.setString(1, currentUsername);
            ResultSet resultSet = findFollowed.executeQuery();
            while (resultSet.next()) {
                following.add(resultSet.getString("followedusername"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // This probably needs to be looked at
        }
        if (following.size() > 0) {
            int j = 0;
            while (true) {
                System.out.println("");
                for (int i = 0; i < 10; i++) {
                    if ((i + j) < following.size()) {
                        String user = following.get(i + j);
                        System.out.println((i + 1) + ": " + user);
                    }
                }
                System.out.println("11: Previous 10 results");
                System.out.println("12: Next 10 results");
                System.out.println("13: Back");
                System.out.println("");
                System.out.print("Please enter your selection: ");
                String input = scanner.nextLine();
                if (input.equals("13")) {
                    break;
                } else if (input.equals("11")) {
                    if (j == 0) {
                        System.out.println("You are already at the first 10 results!");
                    } else {
                        j -= 10;
                    }
                } else if (input.equals("12")) {
                    if (following.size() <= (j + 10)) {
                        System.out.println("There aren't 10 more results to show!");
                    } else {
                        j += 10;
                    }
                } else {
                    int number = Integer.parseInt(input);
                    if ((number + j) > following.size()) {
                        System.out.println("Something about your input is incorrect! Please try again!");
                    } else {
                        number = number + j - 1;
                        String newUser = following.get(number);
                        System.out.println("");
                        System.out.println("You are viewing the following user that you follow:");
                        System.out.println(newUser);
                        System.out.println("Would you like to unfollow this user?");
                        System.out.println("1: Yes");
                        System.out.println("2: No");
                        System.out.println("");
                        System.out.print("Please enter your selection: ");
                        String answer = scanner.nextLine();
                        if (answer.equals("1")) {
                            String deleter = "DELETE FROM follows WHERE username = ? AND followedusername = ?";
                            try (PreparedStatement stopFollowing = ConnectionManager.getConnection()
                                    .prepareStatement(deleter)) {
                                stopFollowing.setString(1, currentUsername);
                                stopFollowing.setString(2, newUser);
                                stopFollowing.executeUpdate();
                                System.out.println("You have stopped following this user!");
                                System.out.println("Their username will remain in your following list");
                                System.out.println("Until you leave the unfollow menu.");
                                System.out.println("");
                            } catch (SQLException e) {
                                e.printStackTrace();
                                // This probably needs to be looked at
                            }
                        } else if (answer.equals("2")) {
                            System.out.println("You did not unfollow this user.");
                            System.out.println("");
                        } else {
                            System.out.println("That is not a valid input!");
                        }
                    }
                }
            }
        } else {
            System.out.println("");
            System.out.println("You do not follow any users!");
            System.out.println("");
        }
    }
}
