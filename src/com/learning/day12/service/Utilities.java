package com.learning.day12.service;

public final class Utilities {
    public static final int MAXIMUM_AMOUNT = 1_000_000;
    public static final int MINIMUM_AMOUNT = 0;

    private Utilities() {}

    public static void rangeCheck(int rangeStart, int rangeEnd, int current) {
        if (current < rangeStart || current > rangeEnd) {
            throw new IllegalArgumentException("Argument can't be < " + rangeStart + " or > " + rangeEnd);
        }
    }

    public static void rangeCheck(int current) {
        rangeCheck(MINIMUM_AMOUNT, MAXIMUM_AMOUNT, current);
    }

    public static void nullCheck(Object object) {
        if (object == null) {
            throw new IllegalArgumentException("Argument can't be NULL");
        }
    }
}
