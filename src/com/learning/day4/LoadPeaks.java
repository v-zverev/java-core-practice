package com.learning.day4;

public class LoadPeaks {
    public static int strongestPeak(int[] load) {
        if (load == null) {
            throw new IllegalArgumentException("Array can't be NULL");
        }
        if (load.length < 3) {
            return -1;
        }
        int peakValuePosition = -1;
        for (int i = 1; i < load.length - 1; i++) {
            int currentValue = load[i], previousValue = load[i - 1], nextValue = load[i + 1];
            if (currentValue > previousValue && currentValue > nextValue) {
                if (peakValuePosition == -1) {
                    peakValuePosition = i;
                } else {
                    peakValuePosition = currentValue > load[peakValuePosition] ? i : peakValuePosition;
                }
            }
        }
        return peakValuePosition;
    }
}
