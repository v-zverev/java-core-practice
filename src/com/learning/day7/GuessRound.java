package com.learning.day7;

public class GuessRound {
    private final WordMask wordMask;
    private int mistakesLeft;
    private final StringBuilder history;

    public GuessRound(SecretWord word, int maxMistakes) {
        if (word == null || (maxMistakes <= 0 || maxMistakes > 10)) {
            throw new IllegalArgumentException("Word can't be NULL, and maximum mistakes must be > 0 and <= 10");
        }
        wordMask = new WordMask(word);
        this.mistakesLeft = maxMistakes;
        history = new StringBuilder();
    }

    public int guess(char letter) {
        if (!((letter >= 'a' && letter <= 'z') || (letter >= 'A' && letter <= 'Z'))) {
            throw new IllegalArgumentException("Letter must be A-Z case-insensitive");
        }
        if(isOver()){
            throw new IllegalStateException("Round is over. There is no sense in guess");
        }
        char normalizedLetter = Character.toUpperCase(letter);
        for (int i = 0; i < history.length(); i++) {
            char currentHistoryChar = history.charAt(i);
            if (normalizedLetter == currentHistoryChar) {
                return -1;
            }
        }
        int newOpenedPositions = wordMask.reveal(letter);
        history.append(normalizedLetter);
        if (newOpenedPositions == 0) {
            mistakesLeft--;
        }
        return newOpenedPositions;
    }

    public String display() {

        return wordMask.display();
    }

    public String history() {

        return history.toString();
    }

    public int mistakesLeft() {
        return mistakesLeft;
    }

    public boolean isWon() {
        return wordMask.isSolved();
    }

    public boolean isOver() {

        return (isWon() || (mistakesLeft() == 0));
    }
}
