package com.joysistvi.s16.activity;

public class Marker extends Pen implements Refillable {
    private boolean isPermanent;

    public Marker(String brand, String color, double weightInGrams, boolean isPermanent) {
        super(brand, color, weightInGrams);
        this.isPermanent = isPermanent;
    }

    public boolean isPermanent() {
        return isPermanent;
    }

    public void setPermanent(boolean permanent) {
        isPermanent = permanent;
    }

    @Override
    public void write() {
        System.out.println("Writing boldly with a marker.");
    }

    @Override
    public void refill() {
        System.out.println("Refilling the marker ink.");
    }

    @Override
    public void prepareToWrite() {
        System.out.println("Removing the marker cap.");
    }

    @Override
    public String toString() {
        String nl = System.lineSeparator();
        return "Type: Marker" + nl
                + super.toString() + nl
                + "Permanent: " + (isPermanent ? "Yes" : "No");
    }
}