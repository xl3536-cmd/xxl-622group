package com.javacli.user_commands;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import com.javacli.oop_models.VGCollection;
import com.javacli.oop_models.VideoGame;
import com.javacli.sql_controllers.CollectionController;
import com.javacli.sql_controllers.PlaysVGController;

/**
 * The `PlayVGCommand` class represents a user command for playing a video game.
 * Users can select a game to play either by searching for a specific game or
 * choosing a random game from their collections.
 */
public class PlayVGCommand implements UserCommand {

    private static Random random = new Random();
    private Scanner scanner = new Scanner(System.in);

    /**
     * Displays options for selecting a game to play.
     */
    public void gamePlayOptions() {
        System.out.println("""
                #####################################################
                    How would you like to select the game to play?
                    1) Search for a game
                    2) Select a random game from a collection
                    3) Return to the main menu
                #####################################################
                """);
    }

    /**
     * Handles invalid user input.
     */
    private void invalidInput() {
        System.out.println("Invalid input, please try again.");
    }

    /**
     * Plays and records game time for a randomly selected game.
     *
     * @param playGame The video game to play.
     */
    private void playAndRecordRandom(VideoGame playGame) {
        // PLAY THE GAME
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();

        Long start = System.currentTimeMillis();
        System.out.println("Now playing: " + playGame.getTitle());
        System.out.println("Start time: " + dtf.format(now));
        System.out.println("To stop game play, input 'STOP'");
        Long stop;
        String input;
        while (true) {
            input = scanner.nextLine();
            if (input.equals("STOP")) {
                stop = System.currentTimeMillis();
                break;
            }
        }
        System.out.println("Done playing...");
        Long timeElapsed = stop - start;
        System.out.println("Played: " + playGame.getTitle());
        System.out.println("Duration: " + timeElapsed / 1000);

        PlaysVGController.recordGamePlay(playGame.getId(), timeElapsed.intValue() / 1000);
    }

    /**
     * Selects a random video game from the given collection.
     *
     * @param c The collection to choose a random game from.
     * @return The randomly selected video game.
     */
    private VideoGame selectRandomVG(VGCollection c) {
        System.out.println("Selecting a random game from the collection...");

        int randomValue = random.nextInt(0, c.getCollectionGames().size());
        return c.getCollectionGames().get(randomValue);
    }

    /**
     * Plays a random game from the user's collections.
     */
    private void randomGameFromCollection() {
        ArrayList<VGCollection> collections = CollectionController.getAllCollections();

        // If the user has more than 1 collection
        if (collections.size() > 1) {
            System.out.println("""
                    You have more than 1 collection...
                    Select a collection from the following to choose a random game.
                    """);

            System.out.println("Possible collections: ");
            ListCollectionsCommand.listCollections(scanner, false);

            int input;
            while (true) {
                input = Integer.parseInt(scanner.nextLine());
                if (input < 1 || input > collections.size()) {
                    System.out.println("Invalid input, try again");
                } else {
                    break;
                }
            }

            VGCollection c = collections.get(input - 1);
            System.out.println(c.getName() + " collection games: ");
            for (int i = 0; i < c.getCollectionGames().size(); i++) {
                System.out.println("\t " + (i + 1) + ") " + c.getCollectionGames().get(i).getTitle());
            }

            VideoGame playGame = selectRandomVG(c);
            playAndRecordRandom(playGame);

        } else if (collections.size() == 1) {
            System.out.println("You have 1 collection...");

            VGCollection c = collections.get(0);
            System.out.println(c.getName() + " collection games: ");
            for (int i = 0; i < c.getCollectionGames().size(); i++) {
                System.out.println("\t " + (i + 1) + ") " + c.getCollectionGames().get(i).getTitle());
            }

            VideoGame playGame = selectRandomVG(c);
            playAndRecordRandom(playGame);

        } else {
            System.out.println("""
                    You don't have any collections. No games to play!
                    Goodbye!
                    """);
        }
    }

    /**
     * Plays a specific game that the user searches for.
     */
    public void individualSearchPlay() {
        playAndRecordRandom(Searcher.searchForOne(scanner));
    }

    @Override
    public void process(Scanner scanner) {
        gamePlayOptions();
        String input = scanner.nextLine();
        if (input.equals("1")) {
            individualSearchPlay();
        } else if (input.equals("2")) {
            randomGameFromCollection();
        } else if (input.equals("3")) {
            return;
        } else {
            invalidInput();
            gamePlayOptions();
        }
    }
}
