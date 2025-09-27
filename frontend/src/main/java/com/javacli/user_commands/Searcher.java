package com.javacli.user_commands;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.time.Duration;
import com.javacli.sql_controllers.SearchController;
import com.javacli.sql_controllers.VideoGameController;
import com.javacli.oop_models.VideoGame;
import com.javacli.oop_models.Developer;
import com.javacli.oop_models.Publisher;
import com.javacli.oop_models.Platform;

/**
 * The `Searcher` class provides functionality to search for video games and
 * display search results.
 * Users can search for games based on various criteria and then view the
 * results, including sorting options.
 */
public class Searcher {
    private static void searchPrompts() {
        System.out.println(
                "################################################################\n" +
                        "#   Search for games based on the options below:               #\n" +
                        "#                                                              #\n" +
                        "#   1) Search by name                                         #\n" +
                        "#   2) Search by platform                                     #\n" +
                        "#   3) Search by release date                                 #\n" +
                        "#   4) Search by price                                        #\n" +
                        "#   5) Search by developer                                    #\n" +
                        "#   6) Search by genre                                        #\n" +
                        "#   7) Back                                                   #\n" +
                        "################################################################\n");
    }

    /**
     * Searches for video games based on user input and criteria.
     *
     * @param scanner The scanner object for reading user input.
     * @return An ArrayList of VideoGame objects matching the search criteria.
     */
    public static ArrayList<VideoGame> search(Scanner scanner) {
        while (true) {
            searchPrompts();
            String input = scanner.nextLine();

            // Return to previous menu
            if (input.equals("7")) {
                break;
            }

            // Parse command
            String command = switch (input) {
                case "1" -> "SELECT vg_id FROM videogame WHERE title ILIKE ? ORDER BY title ASC";
                case "2" -> "SELECT vg.vg_id FROM videogamesreleasedonplatform as r " +
                        "INNER JOIN videogame AS vg ON vg.vg_id = r.vg_id " +
                        "WHERE r.platformname ILIKE ? ORDER BY vg.title ASC";
                case "3" -> "SELECT vg.vg_id FROM videogamesreleasedonplatform as p " +
                        "JOIN videogame AS vg ON vg.vg_id = p.vg_id " +
                        "WHERE p.releasedate::date = ?::date ORDER BY vg.title ASC";
                case "4" -> "SELECT vg.vg_id FROM videogamesreleasedonplatform as p " +
                        "JOIN videogame AS vg ON vg.vg_id = p.vg_id " +
                        "WHERE p.price = ? ORDER BY vg.title ASC";
                case "5" -> "SELECT vg.vg_id FROM videogamesdevelopedbycontributor " +
                        "INNER JOIN videogame vg ON vg.vg_id = videogamesdevelopedbycontributor.vg_id " +
                        "WHERE contributorid = " +
                        "(SELECT contributorid FROM contributor " +
                        "WHERE contributorname ILIKE ?) " +
                        "ORDER BY title ASC";
                case "6" -> "SELECT videogame.vg_id FROM videogameisgenre " +
                        "INNER JOIN videogame ON videogame.vg_id = videogameisgenre.vg_id " +
                        "WHERE genrename ILIKE ? ORDER BY videogame.title ASC";
                default -> null;
            };

            // Small little switch to determine
            // search type (int or string)
            int arguments = switch (input) {
                default -> 0;
                case "3" -> 2;
                case "4" -> 1;
            };

            // Process Command
            if (command == null) {
                System.out.println("Unknown command, try again.");
            } else {
                ArrayList<VideoGame> results = new ArrayList<VideoGame>();
                results = SearchController.search(command, arguments);
                return results;
            }
        }
        // Theoretically this line of code never gets reached, but it
        // stops VSCode from throwing a hissy fit.
        return null;
    }

    /**
     * Allows the user to search for a single video game and select it from the
     * search results.
     *
     * @param scanner The scanner object for reading user input.
     * @return The selected VideoGame object or null if no game is selected.
     */
    public static VideoGame searchForOne(Scanner scanner) {
        ArrayList<VideoGame> results = Searcher.search(scanner);
        if (results != null) {
            if (results.size() == 0) {
                System.out.println("Your search returned no results!");
            } else {
                int j = 0;
                while (true) {
                    for (int i = 0; i < 10; i++) {
                        if ((i + j) < results.size()) {
                            VideoGame game = results.get(i + j);
                            System.out.println((i + 1) + ": " + game.getTitle());
                            Platform platform = game.getPlatform();
                            if (platform != null) {
                                System.out.print(", released on " + platform.getPName());
                            }
                            ArrayList<Developer> devs = game.getDevelopers();
                            System.out.print(", Developed by: ");
                            for (int k = 0; k < devs.size(); k++) {
                                System.out.print(devs.get(k).getName());
                                if (k != (devs.size() - 1)) {
                                    System.out.print(", ");
                                }
                            }
                            ArrayList<Publisher> pubs = game.getPublishers();
                            System.out.print(", Published by: ");
                            for (int k = 0; k < pubs.size(); k++) {
                                System.out.print(pubs.get(k).getName());
                                if (k != (pubs.size() - 1)) {
                                    System.out.print(", ");
                                }
                            }
                            Duration playTimeDuration = Duration.ofSeconds(VideoGameController.getPlaytime(game));
                            System.out.print(String.format(", Playtime: %d hours, %02d minutes, %02d seconds",
                                    playTimeDuration.toHours(), playTimeDuration.toMinutesPart(),
                                    playTimeDuration.toSecondsPart()));
                            System.out.print(", Age Rating: " + game.getEsrbRating().strip());
                            System.out.print(", Star Rating: ");
                            System.out.print(VideoGameController.getRatings(game.getId()));
                            System.out.println("");
                            System.out.println("");
                        }
                    }
                    System.out.println("11: Previous 10 results");
                    System.out.println("12: Next 10 results");
                    System.out.println("13: Choose how to sort");
                    System.out.println("14: Back");
                    System.out.print("Please enter your selection: ");
                    String input = scanner.nextLine();
                    if (input.equals("14")) {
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
                    } else if (input.equals("13")) {
                        sort(results);
                    } else if ((Integer.parseInt(input) - 1 + j) < results.size()) {
                        return results.get(Integer.parseInt(input) - 1 + j);
                    }
                }
            }
        } else {
            System.out.println("Something about the search has failed!");
            System.out.println("Please press enter to return to the menu!");
            scanner.nextLine();
        }
        return null;
    }

    private static void sort(ArrayList<VideoGame> games) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(
                "################################################################\n" +
                        "#   Sort resulting games based on the options below:           #\n" +
                        "#                                                              #\n" +
                        "#   1) Sort by game name                                        #\n" +
                        "#   2) Sort by Price                                             #\n" +
                        "#   3) Sort by genre                                             #\n" +
                        "#   4) Sort by release year                                      #\n" +
                        "################################################################\n");
        System.out.print("Please enter your selection: ");
        String sort = scanner.nextLine();
        System.out.println(
                "################################################################\n" +
                        "#   Sort by ascending or descending:                            #\n" +
                        "#                                                              #\n" +
                        "#   1) Sort ascending                                           #\n" +
                        "#   2) Sort descending                                          #\n" +
                        "################################################################\n");
        System.out.print("Please enter your selection: ");
        String order = scanner.nextLine();

        if (order.equals("1") || order.equals("2")) {
            switch (sort) {
                case "1":
                    Collections.sort(games, (o1, o2) -> o1.getTitle().compareTo(o2.getTitle()));
                    break;
                case "2":
                    Collections.sort(games, (o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice()));
                    break;
                case "3":
                    Collections.sort(games, (o1, o2) -> o1.getGameGenre().get(0).compareTo(o2.getGameGenre().get(0)));
                    break;
                case "4":
                    Collections.sort(games, (o1, o2) -> o1.getReleaseDate().compareTo(o2.getReleaseDate()));
                    break;
                default:
                    System.out.println("Invalid input, please try again.");
                    break;
            }
        }
        if (order.equals("2")) {
            Collections.reverse(games);
        }
        scanner.close();
    }
}
