package com.learning.day7;

public class WordMask {
    private final StringBuilder wordMask;
    private final SecretWord secretWord;

    public WordMask(SecretWord word) {
        if (word == null) {
            throw new IllegalArgumentException("Word can't be NULL");
        }
        wordMask = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            wordMask.append('_');
        }
        secretWord = word;

    }

    public int reveal(char letter) {
        if (!((letter >= 'a' && letter <= 'z') || (letter >= 'A' && letter <= 'Z'))) {
            throw new IllegalArgumentException("Letter must be A-Z case-insensitive");
        }
        int newOpenedPositions = 0;
        for (int i = 0; i < secretWord.length(); i++) {
            char currentSecretWordChar = secretWord.letterAt(i);
            if ((currentSecretWordChar == letter || currentSecretWordChar == Character.toUpperCase(letter)) && wordMask.charAt(i) == '_') {
                wordMask.setCharAt(i, currentSecretWordChar);
                newOpenedPositions++;
            }
        }
        return newOpenedPositions;
    }

    public String display() {

        return wordMask.toString();
    }

    public boolean isSolved() {
        for (int i = 0; i < wordMask.length(); i++) {
            char currentWordMaskChar = wordMask.charAt(i);
            if (currentWordMaskChar == '_') {
                return false;
            }
        }
        return true;
    }
}
