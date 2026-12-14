package com.joysistvi.s16.activity;

public class Main {
    public static void main(String[] args) {
        // Pen cannot be instantiated directly because it is an abstract class (e.g., new Pen(...) causes a compiler error).
        Ballpen ballpen = new Ballpen("Pilot", "Black", 18.5, 0.7);
        Marker marker = new Marker("Pentel", "Red", 30.0, true);
        Pencil pencil = new Pencil("Mongol", "Yellow", 9.5, "2B");

        System.out.println("=== testPen(): Ballpen ===");
        testPen(ballpen);
        System.out.println();

        System.out.println("=== testPen(): Marker ===");
        testPen(marker);
        System.out.println();

        System.out.println("=== testPen(): Pencil ===");
        testPen(pencil);
        System.out.println();

        System.out.println("=== testRefillable() ===");
        testRefillable(ballpen);
        testRefillable(marker);
        testRefillable(pencil);
        System.out.println();

        System.out.println("=== testClickable() ===");
        testClickable(ballpen);
        // Marker and Pencil do not implement Clickable, so passing them to testClickable() causes a compile-time error.
        System.out.println();

        System.out.println("=== Overloaded write() methods ===");
        Pen writingDemo = new Ballpen("Pilot", "Black", 18.5, 0.7);
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }

    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.prepareToWrite();
        pen.store();
    }

    public static void testRefillable(Refillable refillable) {
        refillable.refill();
        System.out.println("Maximum refills: " + Refillable.MAX_REFILLS);
    }

    public static void testClickable(Clickable clickable) {
        clickable.click();
    }
}