package com.learning.day3;

public class SignalLog {
    public static int longestOutage(String log) {
        if (log == null) {
            throw new IllegalArgumentException("Log can't be NULL");
        }
        int currentOutage = 0;
        int maxOutage = 0;
        for (int i = 0; i < log.length(); i++) {
            char currentChar = log.charAt(i);
            if (currentChar != '0' && currentChar != '1') {
                throw new IllegalArgumentException("Log can't be filled by anything, except '0' and '1'");
            }
            if (currentChar == '0') {
                currentOutage++;
            } else {
                if (maxOutage < currentOutage) {
                    maxOutage = currentOutage;
                }
                currentOutage = 0;
            }
        }
        return currentOutage > maxOutage ? currentOutage : maxOutage;
    }
}
