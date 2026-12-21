package com.learning.day6;

public class Day6Test {
    public static void main(String[] args) {
        testFlagHistory();
    }
    private static void testFlagHistory() {
        System.out.println(FlagHistory.firstChange(new int[] {4, 5, 7, 3}, 2));
        System.out.println(FlagHistory.firstChange(new int[] {0, 2, 0, 2}, 1));
        System.out.println(FlagHistory.firstChange(new int[] {8, 10, 14}, 3));
        System.out.println(FlagHistory.firstChange(new int[] {0, 7, -1}, 31));
        try {
            System.out.println(FlagHistory.firstChange(new int[] {}, 32));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(FlagHistory.firstChange(new int[] {-1, -1, -1, 0, 1, 1, 1}, 31));
        System.out.println(FlagHistory.firstChange(new int[] {6, 6, 6, 6, 6}, 2));
    }
}
