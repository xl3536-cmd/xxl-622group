package com.javacli.sql_controllers;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.javacli.ConnectionManager;
import com.javacli.oop_models.VGCollection;
import com.javacli.oop_models.VideoGame;

/**
 * The `CollectionController` class provides methods for managing video game
 * collections in the database.
 */
public class CollectionController {

    /**
     * Retrieves all collections associated with a specific user.
     *
     * @return A list of video game collections.
     */
    public static ArrayList<VGCollection> getAllCollections() {
        String selectQuery = "SELECT * FROM collections where username = ? ORDER BY collectionname";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setString(1, LoginUserController.loggedInUsername);
            ResultSet resultSet = selectStatement.executeQuery();

            ArrayList<VGCollection> result = new ArrayList<VGCollection>();

            while (resultSet.next()) {
                ArrayList<VideoGame> games = VideoGameController
                        .getVideoGamesInCollection(resultSet.getInt("collections_id"));
                String name = resultSet.getString("collectionname");
                String description = resultSet.getString("description");
                int id = resultSet.getInt("collections_id");
                result.add(new VGCollection(id, description, name, games));
            }
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // Handle the exception appropriately
        }
    }

    /**
     * Creates a new video game collection for a user.
     *
     * @param name        The name of the collection.
     * @param description The description of the collection.
     * @return `true` if the collection was successfully created, `false` otherwise.
     */
    public static boolean createCollection(String name, String description) {
        String insertQuery = "INSERT INTO collections (username, collectionname, description) VALUES (?, ?, ?";

        try (PreparedStatement insertStatement = ConnectionManager.getConnection().prepareStatement(insertQuery)) {
            insertStatement.setString(1, LoginUserController.loggedInUsername);
            insertStatement.setString(2, name);
            insertStatement.setString(3, description);

            int affectedRows = insertStatement.executeUpdate();

            if (affectedRows == 0) {
                return false; // Insert failed
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        }
    }

    /**
     * Modifies the name of an existing collection.
     *
     * @param newName The new name for the collection.
     * @param id      The ID of the collection to be modified.
     * @return `true` if the collection was successfully modified, `false`
     *         otherwise.
     */
    public static boolean modifyCollection(String newName, int id) {
        String updateQuery = "UPDATE collections SET collectionname = ? WHERE username = ? AND collections_id = ?";

        try (PreparedStatement updateStatement = ConnectionManager.getConnection().prepareStatement(updateQuery)) {
            updateStatement.setString(1, newName);
            updateStatement.setString(2, LoginUserController.loggedInUsername);
            updateStatement.setInt(3, id);

            int affectedRows = updateStatement.executeUpdate();

            if (affectedRows == 0) {
                return false; // Update failed
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        }
    }

    /**
     * Adds a video game to a collection.
     *
     * @param collection_id The ID of the collection.
     * @param vg_id         The ID of the video game.
     * @return `true` if the video game was successfully added to the collection,
     *         `false` otherwise.
     */
    public static boolean addGameToCollection(int collection_id, int vg_id) {
        // Check if the game is already in the collection
        String checkUniqueQuery = "SELECT count(*) FROM videogamestoredincollection WHERE collections_id = ? AND vg_id = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(checkUniqueQuery)) {
            selectStatement.setInt(1, collection_id);
            selectStatement.setInt(2, vg_id);
            ResultSet resultSet = selectStatement.executeQuery();

            if (resultSet.next()) {
                if (resultSet.getInt("count") > 0) {
                    System.out.println("Error: Game is already in this collection!");
                    return false;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        }

        String insertQuery = "INSERT INTO videogamestoredincollection (vg_id, collections_id) VALUES (?, ?)";

        try (PreparedStatement insertStatement = ConnectionManager.getConnection().prepareStatement(insertQuery)) {
            insertStatement.setInt(1, vg_id);
            insertStatement.setInt(2, collection_id);

            int affectedRows = insertStatement.executeUpdate();

            if (affectedRows == 0) {
                return false; // Insert failed
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        }
    }

    /**
     * Removes a video game from a collection.
     *
     * @param collection_id The ID of the collection.
     * @param vg_id         The ID of the video game.
     * @return `true` if the video game was successfully removed from the
     *         collection, `false` otherwise.
     */
    public static boolean removeGameFromCollection(int collection_id, int vg_id) {
        String deleteQuery = "DELETE from videogamestoredincollection WHERE vg_id = ? AND collections_id = ?";

        try (PreparedStatement updateStatement = ConnectionManager.getConnection().prepareStatement(deleteQuery)) {
            updateStatement.setInt(1, vg_id);
            updateStatement.setInt(2, collection_id);

            int affectedRows = updateStatement.executeUpdate();

            if (affectedRows == 0) {
                return false; // Delete failed
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        }
    }

    /**
     * Retrieves the total playtime of all video games in a collection.
     *
     * @param collection_id The ID of the collection.
     * @return The total playtime in minutes.
     */
    public static int getTotalPlaytime(int collection_id) {
        String selectQuery = "SELECT sum(uvg.timeplayed) " +
                "FROM userplaysvideogame uvg " +
                "INNER JOIN videogamestoredincollection vgc " +
                "ON uvg.vg_id = vgc.vg_id and uvg.username = ? and vgc.collections_id = ?";

        try (PreparedStatement selectStatement = ConnectionManager.getConnection().prepareStatement(selectQuery)) {
            selectStatement.setString(1, LoginUserController.loggedInUsername);
            selectStatement.setInt(2, collection_id);

            ResultSet resultSet = selectStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("sum");
            }
            return 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0; // Handle the exception appropriately
        }
    }

    /**
     * Deletes a collection and all the video games associated with it.
     *
     * @param id The ID of the collection to be deleted.
     * @return `true` if the collection and its associated video games were
     *         successfully deleted, `false` otherwise.
     */
    public static boolean deleteCollection(int id) {
        String deleteGamesQuery = "DELETE from videogamestoredincollection WHERE collections_id = ?";

        try (PreparedStatement updateStatement = ConnectionManager.getConnection().prepareStatement(deleteGamesQuery)) {
            updateStatement.setInt(1, id);

            int affectedRows = updateStatement.executeUpdate();

            if (affectedRows == 0) {
                return false; // Delete failed
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        }

        String deleteQuery = "DELETE from collections WHERE username = ? AND collections_id = ?";

        try (PreparedStatement updateStatement = ConnectionManager.getConnection().prepareStatement(deleteQuery)) {
            updateStatement.setString(1, LoginUserController.loggedInUsername);
            updateStatement.setInt(2, id);

            int affectedRows = updateStatement.executeUpdate();

            if (affectedRows == 0) {
                return false; // Delete failed
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        }
    }
}
