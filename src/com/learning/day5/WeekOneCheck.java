package com.learning.day5;

public class WeekOneCheck {
    public static int countEnabled(int[] flags, int bit) {
        if (flags == null) {
            throw new IllegalArgumentException("Flags can't be NULL");
        }
        if (bit > 31 || bit < 0) {
            throw new IllegalArgumentException("Bit must be 0 - 31");
        }
        int flagsCounter = 0;
        for (int i = 0; i < flags.length; i++) {
            int currentFlag = flags[i];
            if ((currentFlag & (1 << bit)) != 0) {
                flagsCounter++;
            }
        }
        return flagsCounter;
    }

    public static boolean isMirror(String code) {
        if (code == null) {
            throw new IllegalArgumentException("Code can't be NULL");
        }
        if (!code.isEmpty()) {
            for (int i = 0, j = code.length() - 1; i != j; i++, j--) {
                char currentCharFromStart = code.charAt(i);
                char currentCharFromEnd = code.charAt(j);
                if (currentCharFromStart != currentCharFromEnd) {
                    return false;
                }
                if (i == j - 1) {
                    break;
                }
            }
        }
        return true;
    }

    public static int firstMismatch(int[] left, int[] right) {
        if (left == null || right == null) {
            throw new IllegalArgumentException("Arrays can't be NULL");
        }
        int firstDiscrepancy = -1;
        for (int i = 0; i < (left.length < right.length ? left.length : right.length); i++) {
            int currentLeftNum = left[i],  currentRightNum = right[i];
            if (currentLeftNum != currentRightNum) {
                firstDiscrepancy = i;
                return firstDiscrepancy;
            }
        }
        if (left.length != right.length) {
            return Math.min(left.length, right.length);
        }
        return firstDiscrepancy;
    }
}
