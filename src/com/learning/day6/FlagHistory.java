package com.learning.day6;

public class FlagHistory {
    public static int firstChange(int[] samples, int bit) {
        if (samples == null || bit < 0 || bit > 31) {
            throw new IllegalArgumentException("Samples can't be NULL, and 0 <= bit <= 31");
        }
        if (samples.length <= 1) {
            return -1;
        }
        for (int i = 0, previousSampleBitState = samples[0] & (1 << bit); i < samples.length; i++) {
            int currentSample = samples[i];
            int currentSampleBitState = currentSample & (1 << bit);
            if (currentSampleBitState != previousSampleBitState) {
                return i;
            }
        }
        return -1;
    }
}
