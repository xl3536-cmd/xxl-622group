package com.javacli.user_commands;

import java.util.ArrayList;
import java.util.Scanner;

import com.javacli.oop_models.VGCollection;
import com.javacli.oop_models.VideoGame;
import com.javacli.sql_controllers.CollectionController;
import com.javacli.sql_controllers.VideoGameController;

/**
 * The `AddOrDeleteFromCollectionCommand` class represents a user command for
 * adding or deleting video games from a collection.
 */
public class AddOrDeleteFromCollectionCommand implements UserCommand {

    /**
     * Processes the command to add or delete video games from a collection.
     *
     * @param scanner The scanner for user input.
     */
    @Override
    public void process(Scanner scanner) {
        System.out.println("Select which collection to add/remove from:");

        ArrayList<VGCollection> collections = ListCollectionsCommand.listCollections(scanner, false);
        System.out.println(String.format("\t%d) Cancel", collections.size() + 1));

        int input = Integer.parseInt(scanner.nextLine());

        if (input < 1 || input > collections.size()) {
            if (input == collections.size() + 1) {
                System.out.println("Cancelled");
            } else {
                System.out.println("Invalid number");
            }
            return;
        }

        VGCollection collection = collections.get(input - 1);

        System.out.println("1) Add video game");
        System.out.println("2) Delete video game");
        input = Integer.parseInt(scanner.nextLine());

        if (input == 1) {
            // Add
            VideoGame selectedGame = Searcher.searchForOne(scanner);
            if (selectedGame == null) {
                System.out.println("Invalid game");
                return;
            }

            // Warn if the user doesn't own the platform
            if (!VideoGameController.onPlatformOwnedByUser(selectedGame.getId())) {
                System.out.println(
                        "You don't own any platforms that this video game is on! Do you still want to add it to this collection? (y/n)");
                if (scanner.nextLine().toLowerCase().charAt(0) == 'n') {
                    return;
                }
            }

            // Add to collection
            boolean status = CollectionController.addGameToCollection(collection.getCollectionId(),
                    selectedGame.getId());
            if (status) {
                System.out.println("Success!");
            } else {
                System.out.println("Error occurred while adding the game to the collection.");
            }
        } else if (input == 2) {
            // Delete
            System.out.println("Select a game to delete from the collection:");
            for (int i = 0; i < collection.getCollectionGames().size(); i++) {
                System.out.println(String.format("\t%d) %s", i + 1, collection.getCollectionGames().get(i).getTitle()));
            }
            System.out.println(String.format("\t%d) Cancel", collection.getCollectionGames().size() + 1));

            input = Integer.parseInt(scanner.nextLine());

            if (input < 1 || input > collection.getCollectionGames().size()) {
                if (input == collection.getCollectionGames().size() + 1) {
                    System.out.println("Cancelled");
                } else {
                    System.out.println("Invalid number");
                }
                return;
            }

            VideoGame selectedGame = collection.getCollectionGames().get(input - 1);

            boolean status = CollectionController.removeGameFromCollection(collection.getCollectionId(),
                    selectedGame.getId());
            if (status) {
                System.out.println("Success!");
            } else {
                System.out.println("Error occurred while removing the game from the collection.");
            }
        }
    }
}
