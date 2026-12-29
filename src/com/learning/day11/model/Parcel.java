package com.learning.day11.model;

public class Parcel {
    private final String trackingNumber;
    private final int weightGrams;

    public Parcel(String trackingNumber, int weightGrams) {
        if (weightGrams < 1 || weightGrams > 30_000) {
            throw new IllegalArgumentException("Mass of parcel must be in range 1 - 30.000 grams!");
        }
        if (trackingNumber == null || trackingNumber.isEmpty()) {
            throw new IllegalArgumentException("Tracking number can't be NULL or empty!");
        }
        trackingNumber = trackingNumber.strip();
        if (trackingNumber.isEmpty()) {
            throw new IllegalArgumentException("Tracking number contains only unallowed characters (whitespace)!");
        }
        this.trackingNumber = trackingNumber;
        this.weightGrams = weightGrams;
    }

    public String trackingNumber() {
        return trackingNumber;
    }

    public int weightGrams() {
        return weightGrams;
    }
}
