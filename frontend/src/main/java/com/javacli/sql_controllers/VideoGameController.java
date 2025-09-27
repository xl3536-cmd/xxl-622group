package com.javacli.sql_controllers;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.javacli.ConnectionManager;
import com.javacli.oop_models.Platform;
import com.javacli.oop_models.VideoGame;

/**
 * The `VideoGameController` class provides methods for interacting with video
 * game data in the database.
 */
public class VideoGameController {

    /**
     * Retrieves a list of video games in a collection.
     *
     * @param collection_id The ID of the collection.
     * @return An ArrayList of VideoGame objects in the collection.
     */
    public static ArrayList<VideoGame> getVideoGamesInCollection(int collection_id) {
        String selectQuery = "SELECT * FROM videogamestoredincollection vc INNER JOIN videogame v ON v.vg_id = vc.vg_id WHERE vc.collections_id = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setInt(1, collection_id);

            ResultSet resultSetGames = selectStatement.executeQuery();
            ArrayList<VideoGame> games = new ArrayList<>();
            while (resultSetGames.next()) {
                int id = resultSetGames.getInt("vg_id");
                String title = resultSetGames.getString("title");
                String esrb = resultSetGames.getString("esrb_rating");
                games.add(new VideoGame(id, title, esrb, null, null, null, null, 0.00, null));
            }
            return games;
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Handle the exception appropriately
        }
    }

    /**
     * Rates a video game with a specified command.
     *
     * @param command The command for rating the video game.
     * @param game    The video game to be rated.
     */
    public static void rateVideoGame(String command, VideoGame game) {
        try (PreparedStatement rateGame = ConnectionManager.getConnection().prepareStatement(command)) {
            String currentUsername = LoginUserController.loggedInUsername;
            int id = game.getId();
            rateGame.setString(1, currentUsername);
            rateGame.setInt(2, id);
            rateGame.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Checks if a user has already rated a video game.
     *
     * @param command The command for checking the rating.
     * @param game    The video game to be checked.
     * @return `true` if the user has rated the game, `false` otherwise.
     */
    public static boolean checkForRating(String command, VideoGame game) {
        try (PreparedStatement checkRateGame = ConnectionManager.getConnection().prepareStatement(command)) {
            String currentUsername = LoginUserController.loggedInUsername;
            int id = game.getId();
            checkRateGame.setString(1, currentUsername);
            checkRateGame.setInt(2, id);
            ResultSet resultSet = checkRateGame.executeQuery();
            if (resultSet.next()) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves a list of platforms for a video game.
     *
     * @param vg_id The ID of the video game.
     * @return An ArrayList of Platform objects where the video game is released.
     */
    public static ArrayList<Platform> getPlatformsForVideoGame(int vg_id) {
        String selectQuery = "SELECT * FROM videogamesreleasedonplatform WHERE vg_id = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setInt(1, vg_id);

            ResultSet resultSet = selectStatement.executeQuery();
            ArrayList<Platform> platforms = new ArrayList<>();
            while (resultSet.next()) {
                String name = resultSet.getString("platformname");
                platforms.add(new Platform(name, null));
            }
            return platforms;
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Handle the exception appropriately
        }
    }

    /**
     * Checks if a video game is owned by the user on a platform.
     *
     * @param vg_id The ID of the video game.
     * @return `true` if the video game is owned by the user on a platform, `false`
     *         otherwise.
     */
    public static boolean onPlatformOwnedByUser(int vg_id) {
        String selectQuery = "SELECT count(*) FROM userhasplatform up INNER JOIN videogamesreleasedonplatform v ON v.platformname = up.platformname WHERE v.vg_id = ? AND username = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setInt(1, vg_id);
            selectStatement.setString(2, LoginUserController.loggedInUsername);

            ResultSet resultSet = selectStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("count") > 0;
            }

            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        }
    }

    /**
     * Retrieves the total playtime of a video game.
     *
     * @param game The video game to retrieve playtime for.
     * @return The total playtime of the video game in seconds.
     */
    public static int getPlaytime(VideoGame game) {
        int id = game.getId();
        String query = "SELECT timeplayed FROM userplaysvideogame WHERE vg_id = ?";
        int total = 0;
        try (PreparedStatement getTime = ConnectionManager.getConnection().prepareStatement(query)) {
            getTime.setInt(1, id);
            ResultSet resultSet = getTime.executeQuery();
            while (resultSet.next()) {
                total = total + resultSet.getInt("timeplayed");
            }
            return total;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * Retrieves the average ratings for a video game.
     *
     * @param vg_id The ID of the video game.
     * @return The average ratings for the video game.
     */
    public static float getRatings(int vg_id) {
        String selectQuery = "SELECT avg(rating) from userratesvideogame where vg_id = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setInt(1, vg_id);

            ResultSet resultSet = selectStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getFloat("avg");
            }

            return 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
