package com.joysistvi.s12.activity;

import java.util.Scanner;

public class LoadRegistrationCLI {
    static Scanner scanner = new Scanner(System.in);
    static boolean isRunning = true;

    public static void main(String[] args) {
        dialUssdCode();
        scanner.close();
    }

    public static void dialUssdCode() {
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String code = scanner.nextLine().trim();

        if (code.equals("*143#")) {
            promptMainMenu();
        } else {
            System.out.println("Invalid USSD code. Please dial *143#.");
        }
    }

    public static void promptMainMenu() {
        while (isRunning) {
            clearScreen();
            System.out.println("\n        * Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    goPlusPromo();
                    break;
                case 2:
                    goPromo();
                    break;
                case 3:
                    goExtraPromo();
                    break;
                case 4:
                    unli5GPromo();
                    break;
                case 5:
                    allNetPromo();
                    break;
                case 0:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
                    break;
            }
        }
    }

    public static void goPlusPromo() {
        boolean inMenu = true;
        while (inMenu && isRunning) {
            clearScreen();
            System.out.println("\n        *** Go+ Promos ***");
            System.out.println("    [1] Go+99");
            System.out.println("    [2] Go+129");
            System.out.println("    [3] Go+149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("Go+99", "Get 8 GB for all sites + 8GB");
                    break;
                case 2:
                    promoDetailsMenu("Go+129", "Get 10 GB for all sites + 8GB");
                    break;
                case 3:
                    promoDetailsMenu("Go+149", "Get 12 GB for all sites + 8GB");
                    break;
                case 4:
                    inMenu = false;
                    break;
                case 0:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
                    break;
            }
        }
    }

    public static void goPromo() {
        boolean inMenu = true;
        while (inMenu && isRunning) {
            clearScreen();
            System.out.println("\n        *** Go Promos ***");
            System.out.println("    [1] Go50");
            System.out.println("    [2] Go90");
            System.out.println("    [3] Go120");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("Go50", "Get 5 GB for all sites + unli allnet texts");
                    break;
                case 2:
                    promoDetailsMenu("Go90", "Get 8 GB for all sites + unli allnet texts");
                    break;
                case 3:
                    promoDetailsMenu("Go120", "Get 10 GB for all sites + unli allnet texts");
                    break;
                case 4:
                    inMenu = false;
                    break;
                case 0:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
                    break;
            }
        }
    }

    public static void goExtraPromo() {
        boolean inMenu = true;
        while (inMenu && isRunning) {
            clearScreen();
            System.out.println("\n        *** GoEXTRA Promos ***");
            System.out.println("    [1] GoEXTRA99");
            System.out.println("    [2] GoEXTRA129");
            System.out.println("    [3] GoEXTRA149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("GoEXTRA99", "Get 8 GB for all sites + unli allnet calls and texts");
                    break;
                case 2:
                    promoDetailsMenu("GoEXTRA129", "Get 10 GB for all sites + unli allnet calls and texts");
                    break;
                case 3:
                    promoDetailsMenu("GoEXTRA149", "Get 12 GB for all sites + unli allnet calls and texts");
                    break;
                case 4:
                    inMenu = false;
                    break;
                case 0:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
                    break;
            }
        }
    }

    public static void unli5GPromo() {
        boolean inMenu = true;
        while (inMenu && isRunning) {
            clearScreen();
            System.out.println("\n        *** UNLI 5G Promos ***");
            System.out.println("    [1] UNLI 5G 99");
            System.out.println("    [2] UNLI 5G 149");
            System.out.println("    [3] UNLI 5G 199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("UNLI 5G 99", "Unli 5G data + 2 GB non-5G data");
                    break;
                case 2:
                    promoDetailsMenu("UNLI 5G 149", "Unli 5G data + 4 GB non-5G data");
                    break;
                case 3:
                    promoDetailsMenu("UNLI 5G 199", "Unli 5G data + 6 GB non-5G data");
                    break;
                case 4:
                    inMenu = false;
                    break;
                case 0:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
                    break;
            }
        }
    }

    public static void allNetPromo() {
        boolean inMenu = true;
        while (inMenu && isRunning) {
            clearScreen();
            System.out.println("\n        *** ALLNET Promos ***");
            System.out.println("    [1] ALLNET99");
            System.out.println("    [2] ALLNET149");
            System.out.println("    [3] ALLNET199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    promoDetailsMenu("ALLNET99", "Unli allnet calls and texts + 1 GB data");
                    break;
                case 2:
                    promoDetailsMenu("ALLNET149", "Unli allnet calls and texts + 2 GB data");
                    break;
                case 3:
                    promoDetailsMenu("ALLNET199", "Unli allnet calls and texts + 3 GB data");
                    break;
                case 4:
                    inMenu = false;
                    break;
                case 0:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
                    break;
            }
        }
    }

    public static void promoDetailsMenu(String promoName, String description) {
        while (isRunning) {
            clearScreen();
            System.out.println("\n        *** " + promoName + " Promo ***");
            System.out.println("-> " + description);
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {
                case 1:
                    System.out.println("\nYou are now subscribed to " + promoName);
                    isRunning = false;
                    break;
                case 2:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 or 2.");
                    break;
            }
        }
    }

    // Keeps asking until the user enters a valid integer
    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Clears the terminal using ANSI escape codes
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}