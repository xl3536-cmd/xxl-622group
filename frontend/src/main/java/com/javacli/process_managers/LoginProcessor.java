package com.javacli.process_managers;

import com.javacli.oop_models.User;
import com.javacli.sql_controllers.LoginUserController;
import java.util.Scanner;

/**
 * The `LoginProcessor` class handles the user login process, including input
 * prompts,
 * authentication, and user login attempts.
 */
public class LoginProcessor {

        private static Scanner scanner = new Scanner(System.in);
        private static User user;
        private static String input_username;
        private static String input_password;

        /**
         * Displays an error message for incorrect credentials.
         */
        private static void NoUserFound() {
                System.out.println("""
                                Incorrect credentials

                                Retry your credentials
                                """);
                PromptLoginInput();
        }

        /**
         * Prompts the user to enter their username and password.
         */
        private static void PromptLoginInput() {
                System.out.println("Enter username:");
                input_username = scanner.nextLine();

                System.out.println("\nEnter password:");
                input_password = scanner.nextLine();
                System.out.println();
        }

        /**
         * Handles the user login process, including authentication and successful
         * login.
         *
         * @return The authenticated user.
         */
        public static final User loginProcess() {

                // FIRST ATTEMPT TO LOGIN
                while (true) {

                        PromptLoginInput();

                        System.out.println("Attempting to login...");

                        user = LoginUserController.authenticateUser(input_username, input_password);

                        if (user == null) {
                                NoUserFound();
                        } else {
                                assert (user.getUsername().equals(input_username)
                                                && user.getPassword().equals(input_password));

                                LoginUserController.addNewLoginTime(user);
                                
                                StringBuilder t = new StringBuilder();
                                t.append("#       Congrats! You have successfully authenticated.        ");
                                int tLen = t.length();
                                

                                StringBuilder s = new StringBuilder();
                                int len = Math.max(20 + Math.max(user.getUsername().length(), user.getPassword().length()), tLen + 1);
                                
                                StringBuilder h = new StringBuilder();
                                for (int i = 0; i < len; i++) h.append("#");

                                h.append("\n");

                                s.append(h);

                                for (int i = tLen; i < len - 1; i++) t.append(" ");
                                t.append("#\n");

                                s.append(t);
                                
                                StringBuilder empty = new StringBuilder();
                                empty.append("#");
                                for (int i = 1; i < len - 1; i++) empty.append(" ");
                                empty.append("#\n");

                                s.append(empty);
                                
                                StringBuilder u = new StringBuilder();
                                u.append("#       Username: ");
                                u.append(user.getUsername());
                                tLen = u.length();
                                for (int i = tLen; i < len - 1; i++) u.append(" ");
                                u.append("#\n");

                                s.append(u);

                                u = new StringBuilder();
                                u.append("#       Password: ");
                                u.append(user.getPassword());
                                tLen = u.length();
                                for (int i = tLen; i < len - 1; i++) u.append(" ");
                                u.append("#\n");

                                s.append(u);

                                s.append(empty);

                                s.append(h);

                                System.out.println(s.toString());




                                // System.out.println(String.format("""
                                //                 ###########################################################
                                //                 #       Congrats! You have successfully authenticated.    #
                                //                 #                                                         #
                                //                 #       Username: %s
                                //                 #       Password: %s
                                //                 #                                                         #
                                //                 ###########################################################
                                //                 """, user.getUsername(), user.getPassword()));
                                

                                break;
                        }
                }

                return user;
        }
}
