package com.learning.day3;

public class SensorReadings {
    public static int firstDrop(int[] readings) {
        if (readings == null) {
            throw new IllegalArgumentException("Array can't be NULL");
        }
        for (int i = 1; i < readings.length; i++) {
            if (readings[i - 1] > readings[i]) {
                return i;
            }
        }
        return -1;
    }
}
