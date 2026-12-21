package com.learning.day4;

public class CommandLine {
    public static String normalize(String raw) {
        StringBuilder sb = new StringBuilder();
        if (raw == null) {
            throw new IllegalArgumentException("String can't be NULL");
        }
        for (int i = 0; i < raw.length(); i++) {
            char currentChar = raw.charAt(i);
            if (currentChar == '\n' || currentChar == '\r') {
                throw new IllegalArgumentException("String can't contain \\n or \\r codes");
            }
            if (currentChar != ' ' && currentChar != '\t') {
                if (!sb.isEmpty() && (raw.charAt(i - 1) == ' ' || raw.charAt(i - 1) == '\t')) {
                    sb.append(' ');
                }
                sb.append(currentChar);
            }
        }
        return sb.toString();
    }
}
