package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {
        // Sample variables for logical operators
        int age = 28;
        boolean hasTicket = true;

        boolean isWeekend = false;
        boolean isHoliday = true;

        int examScore = 85;
        int num1 = 30;
        int num2 = 45;

        boolean allowedToEnter = (age >= 18) && hasTicket;
        boolean noClassesToday = isWeekend || isHoliday;

        String examResult = (examScore >= 75) ? "Passed" : "Failed";
        int largerNumber = (num1 > num2) ? num1 : num2;

        System.out.println("=========================================");
        System.out.println("    LOGICAL & TERNARY OPERATORS ACTIVITY ");
        System.out.println("=========================================");
        System.out.println("Allowed to enter event : " + allowedToEnter);
        System.out.println("No classes today       : " + noClassesToday);
        System.out.println("Exam Result            : " + examResult);
        System.out.println("Larger Number          : " + largerNumber);
        System.out.println("=========================================");
    }
}