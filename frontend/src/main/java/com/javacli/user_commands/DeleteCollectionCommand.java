package com.javacli.user_commands;

import java.util.ArrayList;
import java.util.Scanner;

import com.javacli.oop_models.VGCollection;
import com.javacli.sql_controllers.CollectionController;

/**
 * The `DeleteCollectionCommand` class represents a user command for deleting an
 * existing collection.
 */
public class DeleteCollectionCommand implements UserCommand {

    /**
     * Executes the command to delete an existing collection.
     *
     * @param scanner The scanner for user input.
     */
    public void process(Scanner scanner) {
        System.out.println("Type the number of the collection to delete:");

        ArrayList<VGCollection> collections = ListCollectionsCommand.listCollections(scanner, false);
        System.out.println(String.format("\t%d) Cancel", collections.size() + 1));

        int input = Integer.parseInt(scanner.nextLine());

        if (input < 1 || input > collections.size()) {
            if (input == collections.size() + 1) {
                System.out.println("Cancelled");
            } else {
                System.out.println("Invalid number");
            }
            return;
        }

        System.out.println("Deleting...");
        VGCollection collection = collections.get(input - 1);
        boolean status = CollectionController.deleteCollection(collection.getCollectionId());

        if (status) {
            System.out.println("Success! The collection has been deleted.");
        } else {
            System.out.println("An error occurred while deleting the collection.");
        }
    }
}
