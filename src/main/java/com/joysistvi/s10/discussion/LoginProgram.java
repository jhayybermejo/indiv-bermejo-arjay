package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "sj5.hmatre26@joysistvi.edu.ph";
        String registeredpassword = "cobypogi123";

        System.out.println("======== LOGIN ========");

        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (email.equals(registeredEmail) && password.equals(registeredpassword)) {
            System.out.println("Login Successful. Welcome to CodeGo");
        } else {
            System.out.println("Invalid email or password.");
        }
    }
}
