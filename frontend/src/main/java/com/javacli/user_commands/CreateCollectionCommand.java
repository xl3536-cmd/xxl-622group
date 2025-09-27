package com.javacli.user_commands;

import java.util.Scanner;

import com.javacli.sql_controllers.CollectionController;

/**
 * The `CreateCollectionCommand` class represents a user command for creating a
 * new collection.
 */
public class CreateCollectionCommand implements UserCommand {

    /**
     * Executes the command to create a new collection.
     *
     * @param scanner The scanner for user input.
     */
    public void process(Scanner scanner) {
        System.out.println("Name for the new collection: ");
        String collectionName = scanner.nextLine();

        System.out.println("Description for the new collection: ");
        String collectionDescription = scanner.nextLine();

        System.out.println("Creating collection...");
        boolean status = CollectionController.createCollection(collectionName, collectionDescription);

        if (status) {
            System.out.println("Success! The new collection has been created.");
        } else {
            System.out.println("An error occurred while creating the collection.");
        }
    }
}
