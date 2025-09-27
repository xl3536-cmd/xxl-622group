package com.javacli.user_commands;

import java.util.Scanner;

/**
 * Calls the searcher, allows a search to be a UserCommand
 */
public class SearchCommand implements UserCommand {
    public void process(Scanner scanner) {
        Searcher.searchForOne(scanner);
    }
}
