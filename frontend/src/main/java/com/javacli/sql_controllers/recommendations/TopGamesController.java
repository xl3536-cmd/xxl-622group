package com.javacli.sql_controllers.recommendations;

import java.sql.*;
import java.util.ArrayList;

import com.javacli.ConnectionManager;
import com.javacli.oop_models.TopGameInfo;
import com.javacli.sql_controllers.LoginUserController;

public class TopGamesController {
    public static ArrayList<TopGameInfo> fetchTop20PopularGamesLast90Days() {
        ArrayList<TopGameInfo> gameList = new ArrayList<>();
        String query = "SELECT v.title AS game_title, v.esrb_rating AS game_rating, SUM(d.timeplayed) AS total_time_played\n"
                + //
                "FROM videogame v\n" + //
                "JOIN userplaysvideogame d ON v.vg_id = d.vg_id\n" + //
                "WHERE d.datetimeopened >= now() - INTERVAL '90' DAY\n" + // Filter for the last 90 days
                "GROUP BY v.title, v.esrb_rating\n" + //
                "ORDER BY total_time_played DESC\n" + //
                "LIMIT 20;";
        try (PreparedStatement statement = ConnectionManager.getConnection().prepareStatement(query)) {

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String gameTitle = resultSet.getString("game_title");
                String gameRating = resultSet.getString("game_rating");
                int totalPlayTime = resultSet.getInt("total_time_played");
                TopGameInfo gameInfo = new TopGameInfo(gameTitle, gameRating, totalPlayTime, null);
                gameList.add(gameInfo);
            }

            resultSet.close();

            return gameList;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ArrayList<TopGameInfo> fetchFollowersTop20Games() {
        ArrayList<TopGameInfo> gameList = new ArrayList<>();
        String query = String.format(
                "SELECT vg.title AS game_title, vg.esrb_rating AS game_rating, SUM(upv.timeplayed) AS total_time_played\n"
                        + //
                        "FROM follows f\n" + //
                        "INNER JOIN userplaysvideogame upv ON f.followedusername = upv.username\n" + //
                        "INNER JOIN videogame vg ON upv.vg_id = vg.vg_id\n" + //
                        "WHERE f.username = '%s'\n" + // Current user name input here
                        "GROUP BY vg.title, vg.esrb_rating\n" + //
                        "ORDER BY total_time_played DESC\n" + //
                        "LIMIT 20;",
                LoginUserController.loggedInUsername);
        try (PreparedStatement statement = ConnectionManager.getConnection().prepareStatement(query)) {

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String gameTitle = resultSet.getString("game_title");
                String gameRating = resultSet.getString("game_rating");
                int totalPlayTime = resultSet.getInt("total_time_played");
                TopGameInfo gameInfo = new TopGameInfo(gameTitle, gameRating, totalPlayTime, null);
                gameList.add(gameInfo);
            }

            resultSet.close();

            return gameList;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ArrayList<TopGameInfo> fetchTop5NewReleasesOfMonth() {
        ArrayList<TopGameInfo> gameList = new ArrayList<>();

        String query = "SELECT vg.title, TO_CHAR(release.releasedate, 'MM YYYY') AS release_date\n" + //
                "FROM videogame vg\n" + //
                "JOIN videogamesreleasedonplatform release ON vg.vg_id = release.vg_id\n" + //
                "JOIN userratesvideogame rate ON vg.vg_id = rate.vg_id\n" + //
                "WHERE TO_CHAR(release.releasedate, 'MM YYYY') = TO_CHAR(CURRENT_DATE, 'MM YYYY')\n" + //
                "GROUP BY vg.title, current_date, release_date\n" + //
                "ORDER BY AVG(rate.rating) DESC\n" + //
                "LIMIT 5;\n";

        try (PreparedStatement statement = ConnectionManager.getConnection().prepareStatement(query)) {

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String gameTitle = resultSet.getString("title");
                String gameReleaseDate = resultSet.getString("release_date");
                TopGameInfo gameInfo = new TopGameInfo(gameTitle, null, 0, gameReleaseDate);
                gameList.add(gameInfo);
            }

            resultSet.close();

            return gameList;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
