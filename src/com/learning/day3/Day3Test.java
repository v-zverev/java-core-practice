package com.learning.day3;

public class Day3Test {
    public static void main(String[] args) {
        testSensorReadings();
        testSignalLog();
    }

    private static void testSensorReadings() {
        System.out.println(SensorReadings.firstDrop(new int[]{18, 18, 21, 17, 14}));
        System.out.println(SensorReadings.firstDrop(new int[]{10, 9, 8, 7}));
        System.out.println(SensorReadings.firstDrop(new int[]{3, 3, 5}));
        System.out.println(SensorReadings.firstDrop(new int[]{-2, -3}));
        System.out.println(SensorReadings.firstDrop(new int[]{0, 0, 0}));
        System.out.println(SensorReadings.firstDrop(new int[]{7}));
        System.out.println(SensorReadings.firstDrop(new int[]{}));
        System.out.println(SensorReadings.firstDrop(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
        System.out.println(SensorReadings.firstDrop(new int[]{1, 2, 3, 4, 7, -8}));
        int[] nullArray = null;
        try {
            System.out.println(SensorReadings.firstDrop(nullArray));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
    }

    private static void testSignalLog() {
        System.out.println(SignalLog.longestOutage("1001000"));
        System.out.println(SignalLog.longestOutage("001001"));
        System.out.println(SignalLog.longestOutage("000"));
        System.out.println(SignalLog.longestOutage("111"));
        System.out.println(SignalLog.longestOutage("11000101100001"));
        System.out.println(SignalLog.longestOutage("0"));
        System.out.println(SignalLog.longestOutage("1"));
        System.out.println(SignalLog.longestOutage(""));
        try {
            System.out.println(SignalLog.longestOutage("0001x"));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        try {
            System.out.println(SignalLog.longestOutage("1 0"));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        try {
            System.out.println(SignalLog.longestOutage(null));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(SignalLog.longestOutage("0000011111"));
        System.out.println(SignalLog.longestOutage("0010011011"));
    }
}
