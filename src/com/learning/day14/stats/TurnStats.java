package com.learning.day14.stats;

import com.learning.day13.model.TurnResult;

class TurnStats {
    private TurnResult currentTurn;
    private int turns;
    private int guesses;

    void record(TurnResult result) {
        if (result == null) {
            throw new IllegalArgumentException("Turn result can't be NULL");
        }
        if (terminalResult() == null) {
            currentTurn = result;
            turns++;
            if (currentTurn.isNewGuess()) {
                guesses++;
            }
        } else {
            throw new IllegalStateException("Can't record result. The game is ended");
        }
    }

    int turns() {
        return turns;
    }

    int newGuesses() {
        return guesses;
    }

    TurnResult terminalResult() {
        if (currentTurn == null) {
            return null;
        }
        return currentTurn.isTerminal() ? currentTurn : null;
    }
}
