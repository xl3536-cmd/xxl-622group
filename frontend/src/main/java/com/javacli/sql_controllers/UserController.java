package com.javacli.sql_controllers;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.javacli.ConnectionManager;
import com.javacli.oop_models.User;
import com.javacli.oop_models.VideoGame;

/**
 * The `CollectionController` class provides methods for managing video game
 * collections in the database.
 */
public class UserController {

    /**
     * Retrieves count of collections associated with a specific user.
     *
     * @return number of collections.
     */
    public static int getCollectionCount(User user) {
        String selectQuery = "SELECT count(*) FROM collections where username = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setString(1, user.getUsername());
            ResultSet resultSet = selectStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("count");
            }
            return 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0; // Handle the exception appropriately
        }
    }

    /**
     * Retrieves count of users a user is following
     *
     * @return count of users the user is following
     */
    public static int getFollowing(User user) {
        String selectQuery = "SELECT count(*) FROM follows where username = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setString(1, user.getUsername());
            ResultSet resultSet = selectStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("count");
            }
            return 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0; // Handle the exception appropriately
        }
    }

    /**
     * Retrieves count of users following a user
     *
     * @return count of followers
     */
    public static int getFollowers(User user) {
        String selectQuery = "SELECT count(*) FROM follows where followedusername = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setString(1, user.getUsername());
            ResultSet resultSet = selectStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("count");
            }
            return 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0; // Handle the exception appropriately
        }
    }

    /**
     * Retrieves top ten games for the user by rating
     *
     * @return count of followers
     */
    public static ArrayList<VideoGame> getTopTenByRating(User user) {
        String selectQuery = "SELECT vg.* FROM userratesvideogame ur JOIN videogame vg on ur.vg_id = vg.vg_id  WHERE ur.username = ? ORDER BY ur.rating DESC LIMIT 10";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setString(1, user.getUsername());
            ResultSet resultSet = selectStatement.executeQuery();

            ArrayList<VideoGame> games = new ArrayList<>();
            while (resultSet.next()) {
                int id = resultSet.getInt("vg_id");
                String title = resultSet.getString("title");
                String esrb = resultSet.getString("esrb_rating");
                games.add(new VideoGame(id, title, esrb, null, null, null, null, 0.00, null));
            }
            return games;
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Handle the exception appropriately
        }
    }

    /**
     * Retrieves top ten games for the user by playtime
     *
     * @return count of followers
     */
    public static ArrayList<VideoGame> getTopTenByPlaytime(User user) {
        String selectQuery = "SELECT sum(upvg.timeplayed) as totalTimePlayed, vg.* FROM userplaysvideogame upvg JOIN videogame vg on upvg.vg_id = vg.vg_id WHERE upvg.username = ? GROUP BY upvg.username, vg.vg_id ORDER BY totalTimePlayed DESC LIMIT 10";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setString(1, user.getUsername());
            ResultSet resultSet = selectStatement.executeQuery();

            ArrayList<VideoGame> games = new ArrayList<>();
            while (resultSet.next()) {
                int id = resultSet.getInt("vg_id");
                String title = resultSet.getString("title");
                String esrb = resultSet.getString("esrb_rating");
                games.add(new VideoGame(id, title, esrb, null, null, null, null, 0.00, null));
            }
            return games;
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Handle the exception appropriately
        }
    }


    /**
     * Retrieves top ten games for the user by playtime and rating
     *
     * @return count of followers
     */
    public static ArrayList<VideoGame> getTopTenByCombination(User user) {
        String selectQuery = "SELECT sum(upvg.timeplayed) * urvg.rating as totalTimePlayed, vg.* FROM userplaysvideogame upvg JOIN videogame vg on upvg.vg_id = vg.vg_id JOIN userratesvideogame urvg on upvg.username = urvg.username AND upvg.vg_id = urvg.vg_id WHERE upvg.username = ? GROUP BY upvg.username, vg.vg_id, urvg.rating ORDER BY totalTimePlayed DESC LIMIT 10";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setString(1, user.getUsername());
            ResultSet resultSet = selectStatement.executeQuery();

            ArrayList<VideoGame> games = new ArrayList<>();
            while (resultSet.next()) {
                int id = resultSet.getInt("vg_id");
                String title = resultSet.getString("title");
                String esrb = resultSet.getString("esrb_rating");
                games.add(new VideoGame(id, title, esrb, null, null, null, null, 0.00, null));
            }
            return games;
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Handle the exception appropriately
        }
    }

}
