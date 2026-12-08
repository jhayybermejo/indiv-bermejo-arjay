package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadSimulator_Activity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Dial USSD Code
        System.out.println("Dial *143# to access Globe Services");
        String code = "";
        while (!code.equals("*143#")) {
            System.out.print("Enter USSD Code: ");
            code = scanner.nextLine();
            if (!code.equals("*143#")) {
                System.out.println("Invalid USSD code. Please dial *143#.");
            }
        }

        // 2. Main Menu
        int mainChoice = 0;
        while (mainChoice < 1 || mainChoice > 5) {
            System.out.println("* Load Registration *");
            System.out.println("[1] Go+");
            System.out.println("[2] Go");
            System.out.println("[3] GoEXTRA");
            System.out.println("[4] UNLI 5G");
            System.out.println("[5] ALLNET");
            System.out.print("Enter a choice: ");
            mainChoice = scanner.nextInt();

            if (mainChoice < 1 || mainChoice > 5) {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        String promoName = "";
        String promoDetails = "";

        // 3. Sub-menus
        if (mainChoice == 1) {
            int subChoice = 0;
            while (subChoice < 1 || subChoice > 3) {
                System.out.println("*** Go+ Promos ***");
                System.out.println("[1] Go+99");
                System.out.println("[2] Go+129");
                System.out.println("[3] Go+149");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    promoName = "Go+99";
                    promoDetails = "Get 8 GB for all sites + 8GB";
                } else if (subChoice == 2) {
                    promoName = "Go+129";
                    promoDetails = "Get 10 GB for all sites + 10GB";
                } else if (subChoice == 3) {
                    promoName = "Go+149";
                    promoDetails = "Get 12 GB for all sites + 12GB";
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        } else if (mainChoice == 2) {
            int subChoice = 0;
            while (subChoice < 1 || subChoice > 3) {
                System.out.println("*** Go Promos ***");
                System.out.println("[1] Go50");
                System.out.println("[2] Go90");
                System.out.println("[3] Go120");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    promoName = "Go50";
                    promoDetails = "Get 5 GB for all sites";
                } else if (subChoice == 2) {
                    promoName = "Go90";
                    promoDetails = "Get 8 GB for all sites";
                } else if (subChoice == 3) {
                    promoName = "Go120";
                    promoDetails = "Get 10 GB for all sites";
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        } else if (mainChoice == 3) {
            int subChoice = 0;
            while (subChoice < 1 || subChoice > 3) {
                System.out.println("*** GoEXTRA Promos ***");
                System.out.println("[1] GoEXTRA99");
                System.out.println("[2] GoEXTRA129");
                System.out.println("[3] GoEXTRA149");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    promoName = "GoEXTRA99";
                    promoDetails = "Get 8 GB for all sites + unli all-net texts";
                } else if (subChoice == 2) {
                    promoName = "GoEXTRA129";
                    promoDetails = "Get 10 GB for all sites + unli all-net texts";
                } else if (subChoice == 3) {
                    promoName = "GoEXTRA149";
                    promoDetails = "Get 12 GB for all sites + unli all-net texts";
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        } else if (mainChoice == 4) {
            int subChoice = 0;
            while (subChoice < 1 || subChoice > 3) {
                System.out.println("*** UNLI 5G Promos ***");
                System.out.println("[1] UNLI 5G 99");
                System.out.println("[2] UNLI 5G 149");
                System.out.println("[3] UNLI 5G 199");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    promoName = "UNLI 5G 99";
                    promoDetails = "Get Unli 5G data + shareable data";
                } else if (subChoice == 2) {
                    promoName = "UNLI 5G 149";
                    promoDetails = "Get Unli 5G data + shareable data";
                } else if (subChoice == 3) {
                    promoName = "UNLI 5G 199";
                    promoDetails = "Get Unli 5G data + shareable data";
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        } else if (mainChoice == 5) {
            int subChoice = 0;
            while (subChoice < 1 || subChoice > 3) {
                System.out.println("*** ALLNET Promos ***");
                System.out.println("[1] ALLNET99");
                System.out.println("[2] ALLNET149");
                System.out.println("[3] ALLNET199");
                System.out.print("Enter a choice: ");
                subChoice = scanner.nextInt();

                if (subChoice == 1) {
                    promoName = "ALLNET99";
                    promoDetails = "Get unli all-net calls & texts + data";
                } else if (subChoice == 2) {
                    promoName = "ALLNET149";
                    promoDetails = "Get unli all-net calls & texts + data";
                } else if (subChoice == 3) {
                    promoName = "ALLNET199";
                    promoDetails = "Get unli all-net calls & texts + data";
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        // 4. Promo Details Menu
        int action = 0;
        while (action != 1 && action != 2) {
            System.out.println("*** " + promoName + " Promo *** -> " + promoDetails);
            System.out.println("[1] Subscribe");
            System.out.println("[2] Exit");
            System.out.print("Enter a choice: ");
            action = scanner.nextInt();

            if (action == 1) {
                System.out.println("You are now subscribed to " + promoName);
            } else if (action == 2) {
                // Ends the program immediately
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}


