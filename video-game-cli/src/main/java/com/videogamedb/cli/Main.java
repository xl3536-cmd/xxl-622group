package com.videogamedb.cli;

import com.videogamedb.cli.commands.*;
import com.videogamedb.cli.util.ConsoleUtils;
import picocli.CommandLine;
import picocli.CommandLine.Command;

import java.util.Scanner;

@Command(name = "videogamedb", description = "Video Game Database CLI Client", mixinStandardHelpOptions = true, subcommands = {
        AuthCommand.class,
        UserCommand.class,
        ContributorCommand.class,
        OwnedGameCommand.class,
        VideoGameCommand.class,
        PlaySessionCommand.class,
        CollectionCommand.class,
        RatingCommand.class,
        PlatformCommand.class,
        FollowCommand.class,
        AccessTimeCommand.class,
        GenreCommand.class,
        PlatformReleaseCommand.class
})
public class Main {
    public static void main(String[] args) {
        if (args.length > 0) {
            int exitCode = new CommandLine(new Main()).execute(args);
            System.exit(exitCode);
        } else {
            // Interactive mode
            runInteractiveMode();
        }
    }

    private static void runInteractiveMode() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            ConsoleUtils.printHeader("Video Game Database CLI");
            System.out.println("1. Authentication");
            System.out.println("2. User Management");
            System.out.println("3. Contributor Management");
            System.out.println("4. Owned Game Management");
            System.out.println("5. Video Game Management");
            System.out.println("6. Play Session Management");
            System.out.println("7. Collection Management");
            System.out.println("8. Rating Management");
            System.out.println("9. Platform Management");
            System.out.println("10. Follow Management");
            System.out.println("11. Access Time Management");
            System.out.println("12. Genre Management");
            System.out.println("13. Platform Release Management");
            System.out.println("14. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    AuthCommand auth = new AuthCommand();
                    auth.run();
                    break;
                case "2":
                    UserCommand user = new UserCommand();
                    user.run();
                    break;
                case "3":
                    ContributorCommand contributor = new ContributorCommand();
                    contributor.run();
                    break;
                case "4":
                    OwnedGameCommand ownedGame = new OwnedGameCommand();
                    ownedGame.run();
                    break;
                case "5":
                    VideoGameCommand videoGame = new VideoGameCommand();
                    videoGame.run();
                    break;
                case "6":
                    PlaySessionCommand playSession = new PlaySessionCommand();
                    playSession.run();
                    break;
                case "7":
                    CollectionCommand collection = new CollectionCommand();
                    collection.run();
                    break;
                case "8":
                    RatingCommand rating = new RatingCommand();
                    rating.run();
                    break;
                case "9":
                    PlatformCommand platform = new PlatformCommand();
                    platform.run();
                    break;
                case "10":
                    FollowCommand follow = new FollowCommand();
                    follow.run();
                    break;
                case "11":
                    AccessTimeCommand accessTime = new AccessTimeCommand();
                    accessTime.run();
                    break;
                case "12":
                    GenreCommand genre = new GenreCommand();
                    genre.run();
                    break;
                case "13":
                    PlatformReleaseCommand platformRelease = new PlatformReleaseCommand();
                    platformRelease.run();
                    break;
                case "14":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }
}