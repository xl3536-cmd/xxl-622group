package com.javacli.user_commands;

import java.util.ArrayList;
import java.util.Scanner;

import com.javacli.oop_models.TopGameInfo;
import com.javacli.sql_controllers.recommendations.PersonalRecommendations;
import com.javacli.sql_controllers.recommendations.TopGamesController;

public class RecommendationsCommand implements UserCommand {

    /**
     * Handles invalid user input.
     */
    private void invalidInput() {
        System.out.println("Invalid input, please try again.");
    }

    public void recommPlayOptions() {
        System.out.println("""
                ################################################################################
                    How would you like to find recommended games?
                    1) The top 20 most popular video games in the last 90 days (rolling)
                    2) The top 20 most popular video games among my followers
                    3) The top 5 new releases of the month (calendar month)
                    4) Recommend video games to play to based on your play history
                    5) Recommend video games to play to based on play history of similar users
                    6) Go Back
                ################################################################################
                """);
    }

    private static void getTop20GamesLast90Days() {

        ArrayList<TopGameInfo> games = TopGamesController.fetchTop20PopularGamesLast90Days();
        System.out.println("Top 20 games in the last 90 days");
        for (TopGameInfo info : games) {
            System.out.println("\t" + info.getName());
        }
    }

    private static void getFollowersTop20Games() {
        ArrayList<TopGameInfo> games = TopGamesController.fetchFollowersTop20Games();
        System.out.println("Top 20 games from your followers:");
        for (TopGameInfo info : games) {
            System.out.println("\t" + info.getName());
        }
    }

    private static void getTop5NewReleasesOfMonth() {
        ArrayList<TopGameInfo> games = TopGamesController.fetchTop5NewReleasesOfMonth();
        System.out.println("Top 5 releases of calendar month:");
        for (TopGameInfo info : games) {
            System.out.println("\t" + info.getName());
        }
    }

    private static void getGamesOnPersonalRecomOnPlayHistory() {
        ArrayList<TopGameInfo> games = PersonalRecommendations.PersonalRecomOnPlayHistory();
        System.out.println("Games recommended based on your play history:");
        for (TopGameInfo info : games) {
            System.out.println("\t" + info.getName());
        }
    }

    private static void getGamesOnSimilarUserOnPlayHistory() {
        ArrayList<TopGameInfo> games = PersonalRecommendations.PersonalRecomOnSimilarUsers();
        System.out.println("Games recommended based on the play history of similar users:");
        for (TopGameInfo info : games) {
            System.out.println("\t" + info.getName());
        }
    }

    @Override
    public void process(Scanner scanner) {
        recommPlayOptions();
        String input = scanner.nextLine();
        if (input.equals("1")) {
            getTop20GamesLast90Days();
        } else if (input.equals("2")) {
            getFollowersTop20Games();
        } else if (input.equals("3")) {
            getTop5NewReleasesOfMonth();
        } else if (input.equals("4")) {
            getGamesOnPersonalRecomOnPlayHistory();
        } else if (input.equals("5")) {
            getGamesOnSimilarUserOnPlayHistory();
        } else if (input.equals("6")) {
            return;
        } else {
            invalidInput();
            recommPlayOptions();
        }
    }

}
