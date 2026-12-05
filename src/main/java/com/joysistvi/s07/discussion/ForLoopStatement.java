package com.joysistvi.s07.discussion;

public class ForLoopStatement {

    public static void main(String[] args) {

        // Program that computes the sum of the numbers from 1 to 10

        int sum = 0; // variable that will store the sum
        // It starts at 0 and is declared OUTSIDE the loop so it keeps its value
        //        11
        for (int i = 1; i < 11; i++) {
            // Add the current value of i to the sum
            // sum = sum + i;
            sum += i;
            // i = 1 -> sum = 1
            // i = 2 -> sum = 3
            // i = 3 -> sum = 6 ..... and so on

        }

        // This line is OUTSIDE the loop so it runs only once after the loop ends
        System.out.println("The sum of numbers from 1 to 10 is: " + sum);
    }
}