package com.javacli.sql_controllers;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.javacli.ConnectionManager;

/**
 * The `PlaysVGController` class provides methods for recording gameplay time
 * for a user and a video game.
 */
public class PlaysVGController {

    /**
     * Records the gameplay time for a user and a video game.
     *
     * @param vgID     The ID of the video game being played.
     * @param duration The duration of the gameplay time in seconds.
     * @return `true` if the gameplay time is recorded successfully, `false`
     *         otherwise.
     */
    public static boolean recordGamePlay(int vgID, int duration) {
        System.out.println("Attempting to record game play...");

        String insertQuery = "INSERT INTO userplaysvideogame (username, vg_id, timeplayed) VALUES (?, ?, ?)";
        try (PreparedStatement ps = ConnectionManager.getConnection().prepareStatement(insertQuery)) {
            ps.setString(1, LoginUserController.loggedInUsername); // get the current username
            ps.setInt(2, vgID); // ID of the video game
            ps.setInt(3, duration); // Duration of playtime in seconds

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                System.out.println("Failed to record game play.");
                return false;
            }
            System.out.println("Gameplay recorded successfully");
            return true; // gameplay recorded successfully
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle the exception as needed.
        }
    }
}
