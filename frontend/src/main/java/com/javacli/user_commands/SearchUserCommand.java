package com.javacli.user_commands;

import java.util.Scanner;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.javacli.ConnectionManager;
import com.javacli.sql_controllers.LoginUserController;
import com.javacli.sql_controllers.UserController;
import com.javacli.oop_models.User;
import com.javacli.oop_models.VideoGame;


/**
 * The `SearchUserCommand` class allows users to search for other users and
 * perform actions like following them.
 * Users can view search results and choose to follow a user they find in the
 * search results.
 */
public class SearchUserCommand implements UserCommand {
    /**
     * Performs a user search and allows the user to view and follow other users.
     *
     * @param scanner The scanner object for reading user input.
     */
    public void process(Scanner scanner) {
        ArrayList<User> results = UserSearcher.search(scanner);
        if (results != null) {
            if (results.size() == 0) {
                System.out.println("Your search returned no results!");
            } else {
                int j = 0;
                while (true) {
                    System.out.println("");
                    for (int i = 0; i < 10; i++) {
                        if ((i + j) < results.size()) {
                            User user = results.get(i + j);
                            System.out.println((i + 1) + ": " + user.getUsername() + ", " + user.getEmail());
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
                        if (results.size() <= (j + 10)) {
                            System.out.println("There aren't 10 more results to show!");
                        } else {
                            j += 10;
                        }
                    } else {
                        int number = Integer.parseInt(input);
                        if ((number + j) > results.size()) {
                            System.out.println("Something about your input is incorrect! Please try again!");
                        } else {
                            number = number + j - 1;
                            User newUser = results.get(number);
                            System.out.println("");
                            System.out.println("You are viewing the following user:");
                            
                            // Profile
                            showUserProfile(newUser);

                            System.out.println("1: Follow");
                            System.out.println("2: Exit");
                            System.out.println("3: View top 10 games (By Rating)");
                            System.out.println("4: View top 10 games (By Playtime)");
                            System.out.println("5: View top 10 games (By Rating and Playtime)");
                            System.out.println("");
                            System.out.print("Please enter your selection: ");
                            String answer = scanner.nextLine();
                            if (answer.equals("1")) {
                                String currentUsername = LoginUserController.loggedInUsername;
                                String checker = "SELECT * FROM follows WHERE username = ? AND followedusername = ?";
                                try (PreparedStatement checkFollow = ConnectionManager.getConnection()
                                        .prepareStatement(checker)) {
                                    checkFollow.setString(1, currentUsername);
                                    checkFollow.setString(2, newUser.getUsername());
                                    ResultSet resultSet = checkFollow.executeQuery();
                                    if (resultSet.next()) {
                                        System.out.println("You already follow this user!");
                                        System.out.println("");
                                    } else {
                                        String command = "INSERT INTO follows (username, followedusername) VALUES (?, ?)";
                                        PreparedStatement followUser = ConnectionManager.getConnection()
                                                .prepareStatement(command);
                                        followUser.setString(2, newUser.getUsername());
                                        followUser.setString(1, currentUsername);
                                        followUser.executeUpdate();
                                        System.out.println("You are now following this user!");
                                        System.out.println("");
                                    }
                                } catch (SQLException e) {
                                    e.printStackTrace();
                                    // This probably needs to be looked at
                                }
                            } else if (answer.equals("2")) {
                                System.out.println("You have not followed this user.");
                                System.out.println("");
                            } else if (answer.equals("3")) {
                                // Get top 10 games
                                System.out.println("\tTop Ten Games (By rating):");
                                ArrayList<VideoGame> topTen = UserController.getTopTenByRating(newUser);
                                for (int i = 0; i < topTen.size(); i++) {
                                    System.out.println(String.format("\t\t%d) %s", i + 1, topTen.get(i).getTitle()));
                                }
                                System.out.println();
                            } else if (answer.equals("4")) {
                                System.out.println("\tTop Ten Games (By playtime):");
                                ArrayList<VideoGame> topTen2 = UserController.getTopTenByPlaytime(newUser);
                                for (int i = 0; i < topTen2.size(); i++) {
                                    System.out.println(String.format("\t\t%d) %s", i + 1, topTen2.get(i).getTitle()));
                                }
                                System.out.println();
                            } else if (answer.equals("5")) {
                                System.out.println("\tTop Ten Games (By combination):");
                                ArrayList<VideoGame> topTen3 = UserController.getTopTenByCombination(newUser);
                                for (int i = 0; i < topTen3.size(); i++) {
                                    System.out.println(String.format("\t\t%d) %s", i + 1, topTen3.get(i).getTitle()));
                                }
                            } else {
                                System.out.println("That is not a valid input!");
                            }
                        }
                    }
                }
            }
        } else {
            System.out.println("");
            System.out.println("Something about the search has failed!");
            System.out.println("Please press enter to return to the menu!");
            scanner.nextLine();
        }
    }
    
    private void showUserProfile(User user) {
        System.out.println(user.getUsername() + ", " + user.getEmail());
        
        // Get number of collections
        int collections = UserController.getCollectionCount(user);
        System.out.println(String.format("\tCollections: %d", collections));

        // Get number of users this user is following
        int following = UserController.getFollowing(user);
        System.out.println(String.format("\tFollowing: %d", following));

        // Get number of users following this user
        int followers = UserController.getFollowers(user);
        System.out.println(String.format("\tFollowers: %d", followers));
    }
}
