package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter number of subjects: ");
        int numSubjects = Integer.parseInt(scanner.nextLine().trim());

        String[] subjects = new String[numSubjects];
        String[] students = new String[numStudents];
        double[][] grades = new double[numStudents][numSubjects];
        String[][] rawGrades = new String[numStudents][numSubjects];
        double[] averages = new double[numStudents];

        System.out.println("\nEnter subject names:");
        for (int j = 0; j < numSubjects; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            subjects[j] = scanner.nextLine().trim();
        }

        for (int i = 0; i < numStudents; i++) {
            System.out.print("\nName of Student " + (i + 1) + ": ");
            students[i] = scanner.nextLine().trim();

            System.out.println("Enter grades for each subject:");
            double sum = 0;
            for (int j = 0; j < numSubjects; j++) {
                System.out.print(subjects[j] + ": ");
                String inputGrade = scanner.nextLine().trim();
                rawGrades[i][j] = inputGrade;
                grades[i][j] = Double.parseDouble(inputGrade);
                sum = sum + grades[i][j];
            }

            averages[i] = sum / numSubjects;
        }

        int studentWidth = 7; // "Student"
        for (int i = 0; i < numStudents; i++) {
            if (students[i].length() > studentWidth) {
                studentWidth = students[i].length();
            }
        }

        int[] subjectWidths = new int[numSubjects];
        for (int j = 0; j < numSubjects; j++) {
            subjectWidths[j] = subjects[j].length();
            for (int i = 0; i < numStudents; i++) {
                if (rawGrades[i][j].length() > subjectWidths[j]) {
                    subjectWidths[j] = rawGrades[i][j].length();
                }
            }
        }

        int avgWidth = 7; // "Average"
        for (int i = 0; i < numStudents; i++) {
            String avgStr = String.format("%.2f", averages[i]);
            if (avgStr.length() > avgWidth) {
                avgWidth = avgStr.length();
            }
        }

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
                System.out.printf("| %-" + subjectWidths[j] + "s ", rawGrades[i][j]);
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