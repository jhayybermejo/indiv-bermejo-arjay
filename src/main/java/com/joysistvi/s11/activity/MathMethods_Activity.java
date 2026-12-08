package com.joysistvi.s11.activity;

public class MathMethods_Activity {
    public static void main(String[] args) {

        // 1. Math.abs()
        // What it does: Removes the negative sign and returns the positive value.
        // Example: Math.abs(-128) turns -128 into 128.
        System.out.println("Math.abs(): " + Math.abs(-128));

        // 2. Math.max()
        // What it does: Compares two numbers and returns the larger one.
        // Example: Math.max(42, 79) compares 42 and 79, outputting 79.
        System.out.println("Math.max(): " + Math.max(42, 79));

        // 3. Math.min()
        // What it does: Compares two numbers and returns the smaller one.
        // Example: Math.min(310, 245) compares 310 and 245, outputting 245.
        System.out.println("Math.min(): " + Math.min(310, 245));

        // 4. Math.pow()
        // What it does: Raises the first number to the power of the second number.
        // Example: Math.pow(2, 5) calculates 2^5 (2 * 2 * 2 * 2 * 2), outputting 32.0.
        System.out.println("Math.pow(): " + Math.pow(2, 5));

        // 5. Math.sqrt()
        // What it does: Finds the square root of a number.
        // Example: Math.sqrt(64) returns the square root of 64, which is 8.0.
        System.out.println("Math.sqrt(): " + Math.sqrt(64));

        // 6. Math.round()
        // What it does: Rounds a decimal to the nearest whole number (.5 and up rounds, below .5 rounds down).
        // Example: Math.round(14.3) rounds down to 14 since .3 is below .5.
        System.out.println("Math.round(): " + Math.round(14.3));

        // 7. Math.ceil()
        // What it does: Always rounds a decimal UP to the next whole number.
        // Example: Math.ceil(6.1) rounds up to 7.0, even though .1 is small.
        System.out.println("Math.ceil(): " + Math.ceil(6.1));

        // 8. Math.floor()
        // What it does: Always rounds a decimal DOWN to the lower whole number.
        // Example: Math.floor(11.8) drops the .8 and rounds down to 11.0.
        System.out.println("Math.floor(): " + Math.floor(11.8));

        // 9. Math.random()
        // What it does: Generates a random decimal from 0.0 up to less than 1.0.
        // Example: Math.random() outputs a new decimal between 0.0 and 0.999... every time the program runs.
        System.out.println("Math.random(): " + Math.random());

        // 10. Math.exp()
        // What it does: Raises Euler's number (e ≈ 2.718) to the given power.
        // Example: Math.exp(3) calculates e^3, outputting approximately 20.09.
        System.out.println("Math.exp(): " + Math.exp(3));
    }
}