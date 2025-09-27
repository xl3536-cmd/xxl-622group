package com.javacli.sql_controllers.recommendations;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.javacli.ConnectionManager;
import com.javacli.oop_models.TopGameInfo;
import com.javacli.sql_controllers.LoginUserController;

public class PersonalRecommendations {
    public static ArrayList<TopGameInfo> PersonalRecomOnPlayHistory() {
        ArrayList<TopGameInfo> gameList = new ArrayList<>();
        String query = """
                SELECT videogame.title, avg(urvg.rating) as rating from videogame
                JOIN videogameisgenre as isgenre on videogame.vg_id = isgenre.vg_id
                JOIN userratesvideogame as urvg on videogame.vg_id = urvg.vg_id
                
                WHERE isgenre.genrename = ANY
                
                    (SELECT vgig.genrename FROM userplaysvideogame as upvg
                            JOIN videogameisgenre as vgig on upvg.vg_id = vgig.vg_id
                
                    WHERE username = ?
                    GROUP BY vgig.genrename
                    ORDER BY count(vgig.genrename) DESC
                
                    LIMIT 3)
                
                GROUP BY videogame.title
                ORDER BY rating DESC
                LIMIT 10

                        """;

        try (PreparedStatement statement = ConnectionManager.getConnection().prepareStatement(query)) {
            statement.setString(1, LoginUserController.loggedInUsername);


            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String gameTitle = resultSet.getString("title");
                String gameRating = resultSet.getString("rating");
                TopGameInfo gameInfo = new TopGameInfo(gameTitle, gameRating, 0, null);
                gameList.add(gameInfo);
            }

            resultSet.close();

            return gameList;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ArrayList<TopGameInfo> PersonalRecomOnSimilarUsers() {
        ArrayList<TopGameInfo> gameList = new ArrayList<>();
        String query = """
                SELECT vg.title, upvg.vg_id, avg(urvg.rating) as rating FROM userplaysvideogame as upvg
                JOIN videogame as vg on upvg.vg_id = vg.vg_id
                JOIN userratesvideogame as urvg on vg.vg_id = urvg.vg_id
                
                WHERE
                    NOT upvg.vg_id = ANY
                        (SELECT vg_id FROM userplaysvideogame
                        WHERE username = ?)
                
                    AND upvg.username = ANY
                        (SELECT username as count from userplaysvideogame as upvg
                        JOIN videogameisgenre as vgig on upvg.vg_id = vgig.vg_id
                        WHERE NOT username = ? AND genrename = ANY
                
                            (SELECT vgig.genrename FROM userplaysvideogame as upvg
                            JOIN videogameisgenre as vgig on upvg.vg_id = vgig.vg_id
                            WHERE username = ?
                            GROUP BY vgig.genrename
                            ORDER BY count(vgig.genrename) DESC
                            LIMIT 3)
                
                        GROUP BY username
                        ORDER BY count(vgig.genrename) DESC
                        LIMIT 5)
                
                GROUP BY upvg.vg_id, vg.title
                ORDER BY rating DESC 
                LIMIT 20

                        """;


        try (PreparedStatement statement = ConnectionManager.getConnection().prepareStatement(query)) {
            statement.setString(1, LoginUserController.loggedInUsername);
            statement.setString(2, LoginUserController.loggedInUsername);
            statement.setString(3, LoginUserController.loggedInUsername);


            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String gameTitle = resultSet.getString("title");
                TopGameInfo gameInfo = new TopGameInfo(gameTitle, "", 0, null);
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
