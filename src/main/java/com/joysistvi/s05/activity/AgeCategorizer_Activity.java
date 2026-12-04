package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        int age = 28;

        System.out.println("========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY");
        System.out.println("========================================");

        if (age < 0 || age > 100) {
            System.out.println("Invalid Age");
            System.out.println("========================================");
            return;
        }
        String category;

        if (age <= 2) {
            category = "Baby";
        } else if (age <= 12) {
            category = "Child";
        } else if (age <= 19) {
            category = "Teenager";
        } else if (age <= 29) {
            category = "Young Adult";
        } else if (age <= 59) {
            category = "Adult";
        } else {
            category = "Senior";
        }

        System.out.println("Age      : " + age);
        System.out.println("Category : " + category);
        System.out.println("========================================");
    }
}