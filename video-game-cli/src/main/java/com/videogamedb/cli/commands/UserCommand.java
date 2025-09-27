package com.videogamedb.cli.commands;

import java.util.List;
import java.util.Scanner;

import com.videogamedb.cli.models.User;
import com.videogamedb.cli.services.UserService;
import com.videogamedb.cli.util.ConsoleUtils;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "user", description = "User management operations")
public class UserCommand implements Runnable {
    private final UserService userService = new UserService();
    private final Scanner scanner = new Scanner(System.in);

    @Option(names = { "-l", "--list" }, description = "List all users")
    private boolean listUsers;

    @Option(names = { "-g", "--get" }, description = "Get user by ID")
    private String userId;

    @Override
    public void run() {
        if (listUsers) {
            listUsers();
        } else if (userId != null) {
            getUserById(userId);
        } else {
            showUserMenu();
        }
    }

    private void showUserMenu() {
        boolean back = false;

        while (!back) {
            ConsoleUtils.printHeader("User Management");
            System.out.println("1. List all users");
            System.out.println("2. Get user by ID");
            System.out.println("3. Create user");
            System.out.println("4. Update user");
            System.out.println("5. Delete user");
            System.out.println("6. Back to main menu");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        listUsers();
                        break;
                    case "2":
                        System.out.print("Enter user ID: ");
                        String id = scanner.nextLine();
                        getUserById(id);
                        break;
                    case "3":
                        createUser();
                        break;
                    case "4":
                        updateUser();
                        break;
                    case "5":
                        deleteUser();
                        break;
                    case "6":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            if (!back) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    private void listUsers() {
        try {
            List<User> users = userService.getAllUsers();
            ConsoleUtils.printTable(users,
                    new String[] { "ID", "Username", "Email", "Role" },
                    user -> new String[] {
                            user.getId(),
                            user.getUsernameEnc(),
                            user.getEmailMasked(),
                            user.getRole()
                    });
        } catch (Exception e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
    }

    private void getUserById(String id) {
        try {
            User user = userService.getUserById(id);
            ConsoleUtils.printObject(user);
        } catch (Exception e) {
            System.out.println("Error fetching user: " + e.getMessage());
        }
    }

    private void createUser() {
        try {
            User user = new User();
            System.out.print("Enter username: ");
            user.setUsernameEnc(scanner.nextLine());
            System.out.print("Enter email: ");
            user.setEmailEnc(scanner.nextLine());
            System.out.print("Enter first name: ");
            user.setFirstNameEnc(scanner.nextLine());
            System.out.print("Enter last name: ");
            user.setLastNameEnc(scanner.nextLine());
            System.out.print("Enter role: ");
            user.setRole(scanner.nextLine());

            User createdUser = userService.createUser(user);
            System.out.println("User created successfully:");
            ConsoleUtils.printObject(createdUser);
        } catch (Exception e) {
            System.out.println("Error creating user: " + e.getMessage());
        }
    }

    private void updateUser() {
        try {
            System.out.print("Enter user ID to update: ");
            String id = scanner.nextLine();

            // Get the existing user first
            User existingUser = userService.getUserById(id);
            if (existingUser == null) {
                System.out.println("User not found with ID: " + id);
                return;
            }

            System.out.println("Current user details:");
            ConsoleUtils.printObject(existingUser);

            System.out.println("\nEnter new values (press Enter to keep current value):");

            System.out.print("Username (" + existingUser.getUsernameEnc() + "): ");
            String username = scanner.nextLine();
            if (!username.isEmpty()) {
                existingUser.setUsernameEnc(username);
            }

            System.out.print("Email (" + existingUser.getEmailEnc() + "): ");
            String email = scanner.nextLine();
            if (!email.isEmpty()) {
                existingUser.setEmailEnc(email);
            }

            System.out.print("First Name (" + existingUser.getFirstNameEnc() + "): ");
            String firstName = scanner.nextLine();
            if (!firstName.isEmpty()) {
                existingUser.setFirstNameEnc(firstName);
            }

            System.out.print("Last Name (" + existingUser.getLastNameEnc() + "): ");
            String lastName = scanner.nextLine();
            if (!lastName.isEmpty()) {
                existingUser.setLastNameEnc(lastName);
            }

            System.out.print("Role (" + existingUser.getRole() + "): ");
            String role = scanner.nextLine();
            if (!role.isEmpty()) {
                existingUser.setRole(role);
            }

            User updatedUser = userService.updateUser(id, existingUser);
            System.out.println("User updated successfully:");
            ConsoleUtils.printObject(updatedUser);
        } catch (Exception e) {
            System.out.println("Error updating user: " + e.getMessage());
        }
    }

    private void deleteUser() {
        try {
            System.out.print("Enter user ID to delete: ");
            String id = scanner.nextLine();

            // Confirm deletion
            System.out.print("Are you sure you want to delete user " + id + "? (y/N): ");
            String confirmation = scanner.nextLine();

            if ("y".equalsIgnoreCase(confirmation) || "yes".equalsIgnoreCase(confirmation)) {
                userService.deleteUser(id);
                System.out.println("User deleted successfully");
            } else {
                System.out.println("Deletion cancelled");
            }
        } catch (Exception e) {
            System.out.println("Error deleting user: " + e.getMessage());
        }
    }
}