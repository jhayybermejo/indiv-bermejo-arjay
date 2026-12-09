package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        // 1. contains() - Checks if the text "Java" exists inside the sentence
        String course = "Java Programming Basics";
        boolean hasJava = course.contains("Java");
        System.out.println("contains(): " + hasJava);

        // 2. endsWith() - Checks if the file name ends with ".java"
        String fileName = "StringMethods_Activity.java";
        boolean isJavaFile = fileName.endsWith(".java");
        System.out.println("endsWith(): " + isJavaFile);

        // 3. startsWith() - Checks if the greeting begins with "Hello"
        String greeting = "Hello, Ryan!";
        boolean startsHello = greeting.startsWith("Hello");
        System.out.println("startsWith(): " + startsHello);

        // 4. indexOf() - Finds the starting position (index) of "bella" (starts at 0)
        String studentList = "Ryan, bella, Jc, Krista";
        int position = studentList.indexOf("bella");
        System.out.println("indexOf(): " + position);

        // 5. trim() - Removes extra spaces from the beginning and end of the string
        String messyName = "   Krista   ";
        String cleanName = messyName.trim();
        System.out.println("trim(): " + cleanName);

        // 6. replace() - Replaces the word "Morning" with "Evening"
        String message = "Good Morning, Jc!";
        String updatedMessage = message.replace("Morning", "Evening");
        System.out.println("replace(): " + updatedMessage);

        // 7. toCharArray() - Converts the word "Ryan" into an array of characters
        String name = "Ryan";
        char[] letters = name.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        // 8. String.valueOf() - Converts an integer number (100) into a String
        int grade = 100;
        String gradeText = String.valueOf(grade);
        System.out.println("valueOf(): " + gradeText);
    }
}