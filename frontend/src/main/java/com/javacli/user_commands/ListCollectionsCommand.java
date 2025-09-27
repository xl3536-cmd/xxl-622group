package com.javacli.user_commands;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Scanner;

import com.javacli.oop_models.VGCollection;
import com.javacli.oop_models.VideoGame;
import com.javacli.sql_controllers.CollectionController;

/**
 * The `ListCollectionsCommand` class represents a user command for listing
 * existing collections.
 */
public class ListCollectionsCommand implements UserCommand {

    /**
     * Lists the collections and optionally prints details about the collections,
     * including the number of games and total playtime.
     *
     * @param scanner    The scanner for user input.
     * @param printGames If true, details about the collections, including the
     *                   number of games and playtime, are printed.
     * @return An ArrayList of VGCollection objects representing the collections.
     */
    public static ArrayList<VGCollection> listCollections(Scanner scanner, boolean printGames) {
        ArrayList<VGCollection> collections = CollectionController.getAllCollections();

        for (int i = 0; i < collections.size(); i++) {
            // Print title and description
            System.out.println(String.format("\t%d) %s", i + 1, collections.get(i).getName()));
            System.out.println(String.format("\t\tDescription: %s", collections.get(i).getDescription()));
            if (printGames && collections.get(i).getCollectionGames() != null) {
                // Print number of games
                System.out.println(
                        String.format("\t\tNumber of games: %d", collections.get(i).getCollectionGames().size()));

                // Show playtime
                int playTime = CollectionController.getTotalPlaytime(collections.get(i).getCollectionId());
                Duration playTimeDuration = Duration.ofSeconds(playTime);
                System.out.println(String.format("\t\tTotal Playtime: %d hours, %02d minutes, %02d seconds",
                        playTimeDuration.toHours(), playTimeDuration.toMinutesPart(),
                        playTimeDuration.toSecondsPart()));

                // Print video games
                for (VideoGame game : collections.get(i).getCollectionGames()) {
                    System.out.println(String.format("\t\t\t%s", game.getTitle()));
                }
            }
            System.out.println();
        }

        return collections;
    }

    /**
     * Executes the command to list collections and prints details about them.
     *
     * @param scanner The scanner for user input.
     */
    public void process(Scanner scanner) {
        System.out.println("Collections:");
        listCollections(scanner, true);
    }
}
