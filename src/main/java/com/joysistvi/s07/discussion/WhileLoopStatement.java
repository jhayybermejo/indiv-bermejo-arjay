package com.joysistvi.s07.discussion;

public class WhileLoopStatement {

    public static void main(String[] args) {
        // syntax

        /*
            while (condition) {
            }
         */

        // Print numbers from 1 to 10

        int count = 1;

        while (true) {
            System.out.println(count + ": Arjay");
            count++;

            if (count > 1000) {
                break; // break/stop the loop immediately

            }
        }

        System.out.println("loop ended.");
    }
}