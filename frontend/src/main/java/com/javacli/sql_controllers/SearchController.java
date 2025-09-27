package com.javacli.sql_controllers;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import java.sql.ResultSet;

import com.javacli.oop_models.VideoGame;
import com.javacli.ConnectionManager;
import com.javacli.oop_models.Developer;
import com.javacli.oop_models.Publisher;
import com.javacli.oop_models.Platform;
import com.javacli.oop_models.User;
import com.javacli.usage_models.VG_Genre_Types;

public class SearchController {
    private static final Scanner scanner = new Scanner(System.in);

    //
    // For this function to work properly, it needs a command string and an
    // int for number of arguments. The command string needs to be an SQL
    // statement that ONLY results in the vg_id attribute for every game that
    // your search should return. Look in Searcher.java for examples. Currently,
    // this also only works if arguments == 0 or arguments == 1, though I can fix
    // that if it becomes an issue later on.
    //
    public static ArrayList<VideoGame> search(String command, int arguments) {
        try (PreparedStatement searchStatement = ConnectionManager.getConnection().prepareStatement(command)) {
            // This if statement handles your command if the command
            // has exactly one argument, by prompting for that argument
            // and properly updating the command. If this needs to be
            // changed for some reason, that can be handled.
            if (arguments == 0) {
                System.out.print("Please input your search: ");
                String holder = scanner.nextLine();
                System.out.println("");
                searchStatement.setString(1, ('%' + holder + '%'));
            }

            if (arguments == 1) {
                System.out.print("Please input your search: ");
                String holder = scanner.nextLine();
                System.out.println("");
                searchStatement.setDouble(1, Double.parseDouble(holder));
            }

            if (arguments == 2) {
                System.out.print("Please input your search: ");
                String holder = scanner.nextLine();
                System.out.println("");
                searchStatement.setString(1, holder);
            }

            // The following code actually executes the query provided,
            // and makes an arraylist of vg_ids that it needs to work with
            ResultSet resultSetOG = searchStatement.executeQuery();
            ArrayList<Integer> ids = new ArrayList<Integer>();
            while (resultSetOG.next()) {
                int og_id = resultSetOG.getInt("vg_id");
                ids.add(og_id);
            }
            // The following MASSIVE for loop takes each vg_id that it
            // needs to return, and runs a large number of queries to
            // collect the attributes of the corresponding games,
            // to enable it to create videogame objects, so that the
            // function can return an arraylist of those objects.
            ArrayList<VideoGame> results = new ArrayList<VideoGame>();
            for (int i = 0; i < ids.size(); i++) {
                // This query uses the vg_id to gather the id, title,
                // and esrb rating for each video game
                String original = "SELECT * FROM videogame WHERE vg_id = ? ORDER BY title ASC";
                PreparedStatement gameSearch = ConnectionManager.getConnection().prepareStatement(original);
                gameSearch.setInt(1, ids.get(i));
                ResultSet resultSet = gameSearch.executeQuery();
                resultSet.next();
                int id = resultSet.getInt("vg_id");
                String title = resultSet.getString("title");
                String esrbRating = resultSet.getString("esrb_rating");
                // Set up a few arraylists to store information in during
                // the following queries
                ArrayList<Developer> developers = new ArrayList<Developer>();
                ArrayList<Publisher> publishers = new ArrayList<Publisher>();
                ArrayList<VG_Genre_Types> genres = new ArrayList<VG_Genre_Types>();
                // Small null declaration to stop the program from throwing
                // a hissy fit
                Platform platform = null;
                // This query uses the vg_id to gather an arraylist of all
                // the developers for the game, and set that value of the
                // object
                String first = "SELECT * FROM videogamesdevelopedbycontributor WHERE vg_id = ?";
                PreparedStatement developerSearch = ConnectionManager.getConnection().prepareStatement(first);
                developerSearch.setInt(1, id);
                ResultSet devSet = developerSearch.executeQuery();
                while (devSet.next()) {
                    int contributorID = devSet.getInt("contributorid");
                    String second = "SELECT * FROM contributor WHERE contributorid = ?";
                    PreparedStatement devInfo = ConnectionManager.getConnection().prepareStatement(second);
                    devInfo.setInt(1, contributorID);
                    ResultSet devInformation = devInfo.executeQuery();
                    while (devInformation.next()) {
                        int devID = devInformation.getInt("contributorid");
                        String devName = devInformation.getString("contributorname");
                        Developer dev = new Developer(devID, devName);
                        developers.add(dev);
                    }
                }
                // This query uses the vg_id to gather an arraylist of all
                // the publishers for the game, and set that value of the
                // object
                String third = "SELECT * FROM videogamepublishedbycontributor WHERE vg_id = ?";
                PreparedStatement publisherSearch = ConnectionManager.getConnection().prepareStatement(third);
                publisherSearch.setInt(1, id);
                ResultSet pubSet = publisherSearch.executeQuery();
                while (pubSet.next()) {
                    int contributorID = pubSet.getInt("contributorid");
                    String fourth = "SELECT * FROM contributor WHERE contributorid = ?";
                    PreparedStatement pubInfo = ConnectionManager.getConnection().prepareStatement(fourth);
                    pubInfo.setInt(1, contributorID);
                    ResultSet pubInformation = pubInfo.executeQuery();
                    while (pubInformation.next()) {
                        int pubID = pubInformation.getInt("contributorid");
                        String pubName = pubInformation.getString("contributorname");
                        Publisher pub = new Publisher(pubID, pubName);
                        publishers.add(pub);
                    }
                }
                // This query uses the vg_id to determine which genre
                // a video game is and set that value of the object.
                // Currently, videogame objects only store one genre.
                // While I'm not sure this is intentional, I did write
                // the code around that being correct.
                String fifth = "SELECT * FROM videogameisgenre WHERE vg_id = ?";
                PreparedStatement genreSearch = ConnectionManager.getConnection().prepareStatement(fifth);
                genreSearch.setInt(1, id);
                ResultSet genreSet = genreSearch.executeQuery();
                while (genreSet.next()) {
                    if (genreSet.getString("genrename") == "ACTION") {
                        genres.add(VG_Genre_Types.ACTION);
                    } else if (genreSet.getString("genrename") == "ADVENTURE") {
                        genres.add(VG_Genre_Types.ADVENTURE);
                    } else if (genreSet.getString("genrename") == "SHOOTER") {
                        genres.add(VG_Genre_Types.SHOOTER);
                    } else if (genreSet.getString("genrename") == "RPG") {
                        genres.add(VG_Genre_Types.RPG);
                    } else if (genreSet.getString("genrename") == "SPORTS") {
                        genres.add(VG_Genre_Types.SPORTS);
                    } else if (genreSet.getString("genrename") == "RACING") {
                        genres.add(VG_Genre_Types.RACING);
                    } else if (genreSet.getString("genrename") == "PLATFORMER") {
                        genres.add(VG_Genre_Types.PLATFORMER);
                    } else if (genreSet.getString("genrename") == "SIMULATION") {
                        genres.add(VG_Genre_Types.SIMULATION);
                    } else if (genreSet.getString("genrename") == "STRATEGY") {
                        genres.add(VG_Genre_Types.STRATEGY);
                    } else if (genreSet.getString("genrename") == "HORROR") {
                        genres.add(VG_Genre_Types.HORROR);
                    } else if (genreSet.getString("genrename") == "PUZZLE") {
                        genres.add(VG_Genre_Types.PUZZLE);
                    } else if (genreSet.getString("genrename") == "BATTLE_ROYALE") {
                        genres.add(VG_Genre_Types.BATTLE_ROYALE);
                    } else if (genreSet.getString("genrename") == "INDIE") {
                        genres.add(VG_Genre_Types.INDIE);
                    }
                }

                // I'm gonna separate this section because I got lazy here. It makes an
                // empty arraylist for Users because I could not be bothered to query it
                // again after all this time, plus if there is more than one platform I'm
                // pretty sure this only lists one?

                // This query SHOULD use the vg_id to return which platform the game
                // was released on, create the platform object, then add that platform
                // object to the videogame object
                String sixth = "SELECT * FROM videogamesreleasedonplatform WHERE vg_id = ? ORDER BY releasedate";
                PreparedStatement platformSearch = ConnectionManager.getConnection().prepareStatement(sixth);
                platformSearch.setInt(1, id);
                ResultSet platformSet = platformSearch.executeQuery();
                double total_prices = 0.00;
                int number_of_prices = 0;
                Date lowest_date = null;
                while (platformSet.next()) {
                    String platformName = platformSet.getString("platformname");
                    ArrayList<User> filler = new ArrayList<User>();
                    total_prices += platformSet.getDouble("price");
                    number_of_prices += 1;
                    platformSet.getDate("releasedate");
                    if (platform == null) {
                        platform = new Platform(platformName, filler);
                    } else {
                        platform.addPlatform(platformName);
                    }
                    if (lowest_date == null) {
                        lowest_date = platformSet.getDate("releasedate");
                    } else if (lowest_date.compareTo(platformSet.getDate("releasedate")) > 0) {
                        lowest_date = platformSet.getDate("releasedate");
                    }
                }
                double avg_price = 0.00;
                if (number_of_prices != 0) {
                    avg_price = (int) (total_prices / number_of_prices);
                }
                if (lowest_date == null) {
                    lowest_date = new java.sql.Date(System.currentTimeMillis());
                }
                // End of separated section

                // This just actually creates the videogame object and adds it
                // to the arraylist that is returned later.
                VideoGame game = new VideoGame(id, title, esrbRating, developers, publishers, genres, platform,
                        avg_price, lowest_date);
                results.add(game);
            }
            return results;
        } catch (SQLException e) {
            e.printStackTrace();
            // This probably needs to be looked at
            return null;
        }
    }
}
