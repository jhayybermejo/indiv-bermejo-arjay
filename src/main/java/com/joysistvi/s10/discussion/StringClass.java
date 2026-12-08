package com.joysistvi.s10.discussion;
import java.util.Scanner;

public class StringClass {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "Jbermejo@gmail.com";
        String registeredPassword = "12345678";

        // --- ATTEMPT 1 ---
        System.out.println("=== LOGIN ===");
        System.out.println("Attempt: 1");
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
            System.out.println("Login successful. Welcome to CodeGo!");
        } else {
            System.out.println("Invalid email or password.");

            // --- ATTEMPT 2 ---
            System.out.println("=== LOGIN ===");
            System.out.println("Attempt: 2");
            System.out.print("Enter email: ");
            email = scanner.nextLine();
            System.out.print("Enter password: ");
            password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("Login successful. Welcome to CodeGo!");
            } else {
                System.out.println("Invalid email or password.");

                // --- ATTEMPT 3 ---
                System.out.println("=== LOGIN ===");
                System.out.println("Attempt: 3");
                System.out.print("Enter email: ");
                email = scanner.nextLine();
                System.out.print("Enter password: ");
                password = scanner.nextLine();

                if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                    System.out.println("Login successful. Welcome to CodeGo!");
                } else {
                    System.out.println("Invalid email or password.");
                    System.out.println("Your account access has too many attempts. Exiting program.");
                }
            }
        }

        scanner.close();
    }
}