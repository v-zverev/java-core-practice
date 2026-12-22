package com.learning.day7;

import java.util.Locale;

public class SecretWord {
    private final String word;

    public SecretWord(String raw) {
        wordCheck(raw);
        word = raw.toUpperCase(Locale.ROOT);
    }

    public int length() {
        return word.length();
    }

    public char letterAt(int index) {
        if (index < 0 || index >= word.length()) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        return word.charAt(index);
    }

    public boolean matches(String attempt) {
        if (wordCheck(attempt)) {
            return word.equalsIgnoreCase(attempt);
        }
        return false;

    }

    private boolean wordCheck(String word) {
        if (word == null || word.isEmpty()) {
            if (this.word == null) {
                throw new IllegalArgumentException("Word can't be NULL or empty");
            }
            return false;
        }
        for (int i = 0; i < word.length(); i++) {
            char currentChar = word.charAt(i);
            if (!((currentChar >= 'A' && currentChar <= 'Z') || (currentChar >= 'a' && currentChar <= 'z'))) {
                if (this.word == null) {
                    throw new IllegalArgumentException("Word can contain only letters A-Z case-insensitive");
                }
                return false;
            }
        }
        return true;
    }
}
