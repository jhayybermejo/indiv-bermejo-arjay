package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Declare the array
        int[] numbers = new int[5];

        // 2. Ask for five numbers
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // 3. Display the entered numbers
        System.out.print("\nNumbers entered: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // 4. Calculate the sum and average
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum = sum + numbers[i];
        }
        double average = (double) sum / 5;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        // 5. Optional Stretch Goal: Highest and Lowest
        int highest = numbers[0];
        int lowest = numbers[0];

        for (int i = 1; i < 5; i++) {
            if (numbers[i] > highest) {
                highest = numbers[i];
            }
            if (numbers[i] < lowest) {
                lowest = numbers[i];
            }
        }

        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);

        scanner.close();
    }
}