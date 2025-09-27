package com.javacli.user_commands;

import java.util.Scanner;

/**
 * Interface for all user commands
 */
public interface UserCommand {

    /*
     * Executes the command
     */
    public void process(Scanner scanner);
}
