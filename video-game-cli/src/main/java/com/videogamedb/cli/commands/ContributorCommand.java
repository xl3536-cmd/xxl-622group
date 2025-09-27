package com.videogamedb.cli.commands;

import com.videogamedb.cli.models.Contributor;
import com.videogamedb.cli.services.ContributorService;
import com.videogamedb.cli.util.ConsoleUtils;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.Scanner;

@Command(name = "contributor", description = "Contributor management operations")
public class ContributorCommand implements Runnable {
    private final ContributorService contributorService = new ContributorService();
    private final Scanner scanner = new Scanner(System.in);

    @Option(names = { "-l", "--list" }, description = "List all contributors")
    private boolean listContributors;

    @Option(names = { "-g", "--get" }, description = "Get contributor by ID")
    private String contributorId;

    @Option(names = { "-t", "--type" }, description = "Get contributors by type")
    private String type;

    @Option(names = { "-s", "--search" }, description = "Search contributors by name")
    private String searchName;

    @Override
    public void run() {
        if (listContributors) {
            listContributors();
        } else if (contributorId != null) {
            getContributorById(contributorId);
        } else if (type != null) {
            getContributorsByType(type);
        } else if (searchName != null) {
            searchContributorsByName(searchName);
        } else {
            showContributorMenu();
        }
    }

    private void showContributorMenu() {
        boolean back = false;

        while (!back) {
            ConsoleUtils.printHeader("Contributor Management");
            System.out.println("1. List all contributors");
            System.out.println("2. Get contributor by ID");
            System.out.println("3. Get contributors by type");
            System.out.println("4. Search contributors by name");
            System.out.println("5. Create contributor");
            System.out.println("6. Update contributor");
            System.out.println("7. Delete contributor");
            System.out.println("8. Back to main menu");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        listContributors();
                        break;
                    case "2":
                        System.out.print("Enter contributor ID: ");
                        String id = scanner.nextLine();
                        getContributorById(id);
                        break;
                    case "3":
                        System.out.print("Enter contributor type: ");
                        String type = scanner.nextLine();
                        getContributorsByType(type);
                        break;
                    case "4":
                        System.out.print("Enter name to search: ");
                        String name = scanner.nextLine();
                        searchContributorsByName(name);
                        break;
                    case "5":
                        createContributor();
                        break;
                    case "6":
                        updateContributor();
                        break;
                    case "7":
                        deleteContributor();
                        break;
                    case "8":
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

    private void listContributors() {
        try {
            List<Contributor> contributors = contributorService.getAllContributors();
            ConsoleUtils.printTable(contributors,
                    new String[] { "ID", "Name", "Type" },
                    contributor -> new String[] {
                            contributor.getClass().get,
                            contributor.getContributorName(),
                            contributor.getType()
                    });
        } catch (Exception e) {
            System.out.println("Error fetching contributors: " + e.getMessage());
        }
    }

    private void getContributorById(String id) {
        try {
            Contributor contributor = contributorService.getContributorById(id);
            ConsoleUtils.printObject(contributor);
        } catch (Exception e) {
            System.out.println("Error fetching contributor: " + e.getMessage());
        }
    }

    private void getContributorsByType(String type) {
        try {
            var contributors = contributorService.getContributorsByType(type);
            ConsoleUtils.printTable(contributors,
                    new String[] { "ID", "Name", "Type" },
                    contributor -> new String[] {
                            contributor.getId(),
                            contributor.getContributorName(),
                            contributor.getType()
                    });
        } catch (Exception e) {
            System.out.println("Error fetching contributors by type: " + e.getMessage());
        }
    }

    private void searchContributorsByName(String name) {
        try {
            var contributors = contributorService.searchContributorsByName(name);
            ConsoleUtils.printTable(contributors,
                    new String[] { "ID", "Name", "Type" },
                    contributor -> new String[] {
                            contributor.getId(),
                            contributor.getContributorName(),
                            contributor.getType()
                    });
        } catch (Exception e) {
            System.out.println("Error searching contributors: " + e.getMessage());
        }
    }

    private void createContributor() {
        try {
            Contributor contributor = new Contributor();
            System.out.print("Enter contributor name: ");
            contributor.setContributorName(scanner.nextLine());
            System.out.print("Enter contributor type: ");
            contributor.setType(scanner.nextLine());
            System.out.print("Enter contributor description: ");
            contributor.setDescription(scanner.nextLine());

            Contributor createdContributor = contributorService.createContributor(contributor);
            System.out.println("Contributor created successfully:");
            ConsoleUtils.printObject(createdContributor);
        } catch (Exception e) {
            System.out.println("Error creating contributor: " + e.getMessage());
        }
    }

    private void updateContributor() {
        try {
            System.out.print("Enter contributor ID to update: ");
            String id = scanner.nextLine();

            Contributor existing = contributorService.getContributorById(id);
            if (existing == null) {
                System.out.println("Contributor not found");
                return;
            }

            System.out.print("Enter new contributor name (" + existing.getContributorName() + "): ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) {
                existing.setContributorName(name);
            }

            System.out.print("Enter new contributor type (" + existing.getType() + "): ");
            String type = scanner.nextLine();
            if (!type.isEmpty()) {
                existing.setType(type);
            }

            System.out.print("Enter new contributor description (" + existing.getDescription() + "): ");
            String description = scanner.nextLine();
            if (!description.isEmpty()) {
                existing.setDescription(description);
            }

            Contributor updatedContributor = contributorService.updateContributor(id, existing);
            System.out.println("Contributor updated successfully:");
            ConsoleUtils.printObject(updatedContributor);
        } catch (Exception e) {
            System.out.println("Error updating contributor: " + e.getMessage());
        }
    }

    private void deleteContributor() {
        try {
            System.out.print("Enter contributor ID to delete: ");
            String id = scanner.nextLine();

            contributorService.deleteContributor(id);
            System.out.println("Contributor deleted successfully");
        } catch (Exception e) {
            System.out.println("Error deleting contributor: " + e.getMessage());
        }
    }
}