package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] students = {"Ryan", "bella", "Jc", "Krista"};
        int numStudents = students.length;

        System.out.print("Enter number of subjects: ");
        int numSubjects = scanner.nextInt();
        scanner.nextLine();

        String[] subjects = new String[numSubjects];
        double[][] grades = new double[numStudents][numSubjects];
        double[] averages = new double[numStudents];

        System.out.println("\nEnter subject names:");
        for (int j = 0; j < numSubjects; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            subjects[j] = scanner.nextLine();
        }

        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nStudent " + (i + 1) + ": " + students[i]);
            System.out.println("Enter grades for each subject:");
            double sum = 0;
            for (int j = 0; j < numSubjects; j++) {
                System.out.print(subjects[j] + ": ");
                grades[i][j] = scanner.nextDouble();
                sum = sum + grades[i][j];
            }
            scanner.nextLine();

            averages[i] = sum / numSubjects;
        }

        int studentWidth = 7;
        for (int i = 0; i < numStudents; i++) {
            if (students[i].length() > studentWidth) {
                studentWidth = students[i].length();
            }
        }

        int[] subjectWidths = new int[numSubjects];
        for (int j = 0; j < numSubjects; j++) {
            if (subjects[j].length() > 6) {
                subjectWidths[j] = subjects[j].length();
            } else {
                subjectWidths[j] = 6;
            }
        }

        int avgWidth = 7;

        System.out.println("\nGrades Report");

        printBorder(studentWidth, subjectWidths, avgWidth);

        System.out.printf("| %-" + studentWidth + "s ", "Student");
        for (int j = 0; j < numSubjects; j++) {
            System.out.printf("| %-" + subjectWidths[j] + "s ", subjects[j]);
        }
        System.out.printf("| %-" + avgWidth + "s |\n", "Average");

        printBorder(studentWidth, subjectWidths, avgWidth);

        for (int i = 0; i < numStudents; i++) {
            System.out.printf("| %-" + studentWidth + "s ", students[i]);

            for (int j = 0; j < numSubjects; j++) {
                if (grades[i][j] % 1 == 0) {
                    System.out.printf("| %-" + subjectWidths[j] + ".0f ", grades[i][j]);
                } else {
                    System.out.printf("| %-" + subjectWidths[j] + ".2f ", grades[i][j]);
                }
            }

            System.out.printf("| %-" + avgWidth + ".2f |\n", averages[i]);
        }

        printBorder(studentWidth, subjectWidths, avgWidth);

        scanner.close();
    }

    public static void printBorder(int studentWidth, int[] subjectWidths, int avgWidth) {
        System.out.print("+");
        for (int k = 0; k < studentWidth + 2; k++) {
            System.out.print("-");
        }
        System.out.print("+");

        for (int j = 0; j < subjectWidths.length; j++) {
            for (int k = 0; k < subjectWidths[j] + 2; k++) {
                System.out.print("-");
            }
            System.out.print("+");
        }

        for (int k = 0; k < avgWidth + 2; k++) {
            System.out.print("-");
        }
        System.out.println("+");
    }
}