package com.javacli.user_commands;

import java.util.Scanner;
import com.javacli.oop_models.VideoGame;
import com.javacli.sql_controllers.VideoGameController;

/**
 * The `RateGameCommand` class represents a user command for rating a video
 * game.
 * Users can rate a specific video game on a scale from 1 to 5 stars.
 */
public class RateGameCommand implements UserCommand {

    /**
     * Processes the user's input for rating a game.
     *
     * @param scanner The scanner object for reading user input.
     */
    public void process(Scanner scanner) {
        VideoGame game = Searcher.searchForOne(scanner);

        while (true) {
            System.out.println("");
            System.out.println("You are currently rating the game: " + game.getTitle());
            System.out.println("");
            System.out.println("1: Rate this game 1/5 stars");
            System.out.println("2: Rate this game 2/5 stars");
            System.out.println("3: Rate this game 3/5 stars");
            System.out.println("4: Rate this game 4/5 stars");
            System.out.println("5: Rate this game 5/5 stars");
            System.out.println("6: Back");
            System.out.println("");
            System.out.print("Please enter your input: ");
            String input = scanner.nextLine();

            if (input.equals("6")) {
                break;
            }

            String check = "SELECT * FROM userratesvideogame WHERE username = ? AND vg_id = ?";
            String confirm = "1";
            String command = String.format("INSERT INTO userratesvideogame (username, vg_id, rating) VALUES (?, ?, %s)",
                    input);

            if (VideoGameController.checkForRating(check, game)) {
                System.out.println("You've already rated this game! Would you like to change your rating?");
                System.out.println("1: Yes, overwrite my rating.");
                System.out.println("Any other input will send you back to the menu without changing your rating.");
                confirm = scanner.nextLine();
                if (confirm.equals("1")) {
                    command = String.format(
                            "UPDATE userratesvideogame SET rating = %s WHERE username = ? AND vg_id = ?", input);
                }
            }

            if (confirm.equals("1")) {
                if (command != null) {
                    VideoGameController.rateVideoGame(command, game);
                    System.out.println("You have rated this game! Now returning to the menu...");
                    break;
                } else {
                    System.out.println("Something went wrong, please enter a valid input!");
                }
            } else {
                break;
            }
        }
    }
}
