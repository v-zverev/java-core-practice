package com.learning.day13.model;

public enum TurnResult {
    HIT(false, true),
    MISS(false, true),
    WIN(true, true),
    LOSS(true, true),
    REPEAT(false, false),
    INVALID(false,false),
    QUIT(true, false),
    EOF(true, false);

    private final boolean isTerminal;
    private final boolean isNewGuess;

    private TurnResult(boolean isTerminal, boolean isNewGuess) {
        this.isTerminal = isTerminal;
        this.isNewGuess = isNewGuess;
    }

    public static TurnResult fromCode(String code) {
        if (code == null) {
            throw new IllegalArgumentException("Code can't be NULL");
        }
        return TurnResult.valueOf(code);
    }

    public boolean isTerminal() {
        return this.isTerminal;
    }

    public boolean isNewGuess() {
        return this.isNewGuess;
    }
}
