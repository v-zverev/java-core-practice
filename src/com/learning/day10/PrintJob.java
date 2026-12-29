package com.learning.day10;

public class PrintJob {
    private final String name;
    private final int minutes;

    public PrintJob(String name, int minutes) {
        if (name == null || name.isEmpty() || name.length() > 30) {
            throw new IllegalArgumentException("Name can't be empty, contain more than 30 characters and be null!");
        }
        if (minutes < 1 || minutes > 1440) {
            throw new IllegalArgumentException("Number of minutes must range from 1 to 1440!");
        }
        for (int i = 0; i < name.length(); i++) {
            char currentChar = name.charAt(i);
            if (!((currentChar >= 'a' && currentChar <= 'z')
                    || (currentChar >= 'A' && currentChar <= 'Z')
                    || (currentChar >= '0' && currentChar <= '9'))) {
                throw new IllegalArgumentException("Name must contain only Latin letters and numbers!");
            }
        }
        this.name = name;
        this.minutes = minutes;
    }

    public String name() {
        return name;
    }

    public int minutes() {
        return minutes;
    }
}
