package com.javacli.user_commands;

import java.util.ArrayList;
import java.util.Scanner;

import com.javacli.oop_models.VGCollection;
import com.javacli.sql_controllers.CollectionController;

/**
 * The `ModifyCollectionCommand` class represents a user command for modifying
 * an existing collection by changing its name.
 */
public class ModifyCollectionCommand implements UserCommand {

    /**
     * Executes the command to modify an existing collection by changing its name.
     *
     * @param scanner The scanner for user input.
     */
    public void process(Scanner scanner) {
        System.out.println("Type the number of the collection to modify:");

        ArrayList<VGCollection> collections = ListCollectionsCommand.listCollections(scanner, false);

        int input = Integer.parseInt(scanner.nextLine());
        if (input < 1 || input > collections.size()) {
            System.out.println("Invalid number");
            return;
        }

        System.out.println("New name:");
        String newName = scanner.nextLine();

        System.out.println("Changing name...");
        VGCollection collection = collections.get(input - 1);
        boolean status = CollectionController.modifyCollection(newName, collection.getCollectionId());

        if (status) {
            System.out.println("Success!");
        } else {
            System.out.println("Error occurred while modifying collection.");
        }
    }
}
