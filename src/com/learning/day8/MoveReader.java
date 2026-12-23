package com.learning.day8;

import java.util.Scanner;

public class MoveReader {
    private final Scanner input;

    public MoveReader(Scanner input) {
        if (input == null) {
            throw new IllegalArgumentException("Input stream can't be NULL");
        }
        this.input = input;
    }

    public String readMove() {
        if (!input.hasNextLine()) {
            return null;
        }
        String line = input.nextLine();
        int lineLength = line.length();
        if (lineLength == 1 || lineLength == 2) {
            for (int i = 0; i < lineLength; i++) {
                char currentChar = line.charAt(i);
                if ((currentChar >= 'a' && currentChar <= 'z' || currentChar >= 'A' && currentChar <= 'Z') && lineLength == 1) {
                    return String.valueOf(Character.toUpperCase(currentChar));
                } else if (currentChar == '/' && i == 0 && lineLength == 2) {
                    boolean nextCharQ = Character.toLowerCase(line.charAt(i + 1)) == 'q';
                    return nextCharQ ? "/q" : "";
                }
            }
        }
        return "";
    }
}
