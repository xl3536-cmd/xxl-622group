package com.javacli;

import java.util.Scanner;

import com.javacli.ConnectionManager;
import com.javacli.custom_errors.LoginUserError;
import com.javacli.custom_errors.NewUserError;
import com.javacli.custom_errors.StdErrorMessages;
import com.javacli.oop_models.User;
import com.javacli.process_managers.LoginProcessor;
import com.javacli.process_managers.NewUserProcessor;
import com.javacli.user_commands.AddOrDeleteFromCollectionCommand;
import com.javacli.user_commands.CreateCollectionCommand;
import com.javacli.user_commands.PlayVGCommand;
import com.javacli.user_commands.DeleteCollectionCommand;
import com.javacli.user_commands.RateGameCommand;
import com.javacli.user_commands.RecommendationsCommand;
import com.javacli.user_commands.ListCollectionsCommand;
import com.javacli.user_commands.ModifyCollectionCommand;
import com.javacli.user_commands.SearchUserCommand;
import com.javacli.user_commands.UserCommand;
import com.javacli.user_commands.UnfollowUsersCommand;
import com.javacli.user_commands.SearchCommand;

/**
 * The `CLI_Main` class serves as the entry point for the Command Line Interface
 * (CLI) application.
 */
public class App {
    private static final Scanner scanner = new Scanner(System.in);
    public static User sessionUser;

    /**
     * Displays a welcome message to the user.
     */
    private static void displayWelcomeMessage() {
        System.out.println("""
                \n\n
                    ####################################
                    #                                  #
                    #              Welcome             #
                    #                                  #
                    ####################################
                        """);
    }

    /**
     * Displays a login message with options for the user to either log in or create
     * a new account.
     */
    private static void displayLoginMessage() {
        System.out.println("""
                -------------------------------------------------
                #################################################

                    Input based on the options below:

                            1) Login
                            2) Create a new account

                #################################################
                -------------------------------------------------
                            """);
    }

    /**
     * Performs user authentication based on the selected option.
     */
    private static void authenticationAction() {
        String input = scanner.nextLine();

        if (input.equals("1")) {
            try {
                sessionUser = LoginProcessor.loginProcess();
                if (sessionUser == null) {
                    throw new LoginUserError();
                }
            } catch (LoginUserError e) {
                e.printError(e.getMessage());
            }
        } else if (input.equals("2")) {
            try {
                sessionUser = NewUserProcessor.createUser();
                if (sessionUser == null) {
                    throw new NewUserError();
                }
            } catch (NewUserError e) {
                e.printError(e.getMessage());
            }
        } else {
            StdErrorMessages.incorrectInput();
            displayLoginMessage();
        }
    }

    /**
     * Displays the main menu options for the user.
     */
    private static void prompts() {
        System.out.println(
                """
                        ####################################################################
                        #   Input based on the options below:                              #
                        #                                                                  #
                        #          1) Create a collection of video games                   #
                        #          2) View a list of all collections by name               #
                        #          3) Search for video games                               #
                        #          4) Add/Delete video games from an existing collection   #
                        #          5) Modify the name of a collection                      #
                        #          6) Delete a collection                                  #
                        #          7) Rate a video game                                    #
                        #          8) Play a video game                                    #
                        #          9) Search for a user                                    #
                        #          10) Unfollow a user                                     #
                        #          11) Search by recommendation                            #
                        #          12) Close connection                                    #
                        ####################################################################

                                """);
    }

    /**
     * Processes user input for the main menu and executes the corresponding
     * commands.
     */
    private static void Query() {
        while (true) {
            prompts();
            String input = scanner.nextLine();

            // End the program
            if (input.equals("12")) {
                break;
            }

            // Parse command
            UserCommand command = switch (input) {
                case "1" -> new CreateCollectionCommand();
                case "2" -> new ListCollectionsCommand();
                case "3" -> new SearchCommand();
                case "4" -> new AddOrDeleteFromCollectionCommand();
                case "5" -> new ModifyCollectionCommand();
                case "6" -> new DeleteCollectionCommand();
                case "7" -> new RateGameCommand();
                case "8" -> new PlayVGCommand();
                case "9" -> new SearchUserCommand();
                case "10" -> new UnfollowUsersCommand();
                case "11" -> new RecommendationsCommand();
                default -> null;
            };

            // Process the command
            if (command == null) {
                System.out.println("Unknown command, try again.");
            } else {
                command.process(scanner);
            }
        }
    }

    /**
     * The main processing logic of the application.
     */
    private static void MainProcess() {
        boolean connectionResult = ConnectionManager.initConnection();

        if (!connectionResult) {
            System.out.println("Connection Failed!");
            return;
        }

        System.out.println("Connection Success!");

        // Display the welcome message
        displayWelcomeMessage();

        // Process to prompt the user to log in or sign up
        displayLoginMessage();

        // Carries out the authentication
        authenticationAction();

        // REST OF APPLICATION
        Query();

        System.out.println("Closing connection...");
        ConnectionManager.close();
    }

    /**
     * The main entry point of the CLI application.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        MainProcess();
    }
}
