package com.javacli.sql_controllers;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import java.sql.ResultSet;

import com.javacli.ConnectionManager;
import com.javacli.oop_models.User;
import com.javacli.oop_models.VGCollection;
import java.util.Date;

public class UserSearchController {
    private static final Scanner scanner = new Scanner(System.in);

    //
    // This search is a bit less complicated than the game search.
    // It only needs a command string to function. The command needs to
    // be an SQL statement that gets all of the information from the users
    // table for each user that you need. Look at UserSearcher.java for
    // examples of this.
    //
    public static ArrayList<User> search(String command) {
        try (PreparedStatement searchStatement = ConnectionManager.getConnection().prepareStatement(command)) {
            // Prompt the user to input their search based on the query
            // type they chose.
            System.out.print("Please input your search: ");
            String holder = scanner.nextLine();
            System.out.println("");
            // Perform the actual query, and set up the resultset
            searchStatement.setString(1, ('%' + holder + '%'));
            ResultSet resultSet = searchStatement.executeQuery();
            ArrayList<User> results = new ArrayList<User>();
            // Go through the resultset and simply gather all the required
            // data to create the user object, add it to the array list,
            // and then later return it.
            while (resultSet.next()) {
                String username = resultSet.getString("username");
                String firstName = resultSet.getString("firstname");
                String lastName = resultSet.getString("lastname");
                String email = resultSet.getString("email");
                String password = resultSet.getString("password");
                Date dateCreated = resultSet.getDate("created_at");
                // Currently, it doesn't seem like we have a reason to actually
                // gather the following three attributes of the user in this controller,
                // so I just set them up without the data below, but if we need
                // this info at some time in the future, I can flesh these out
                ArrayList<User> followers = new ArrayList<User>();
                ArrayList<Date> accountAccesses = null;
                ArrayList<VGCollection> userVGCollections = new ArrayList<VGCollection>();
                // Create the User object with the gathered data and add it to the
                // arraylist that will be returned
                User user = new User(username, password, email, dateCreated, firstName, lastName, followers,
                        accountAccesses, userVGCollections);
                results.add(user);
            }
            return results;
        } catch (SQLException e) {
            e.printStackTrace();
            // This probably needs to be looked at
            return null;
        }
    }
}
