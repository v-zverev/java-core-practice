package com.learning.day13.game;

import com.learning.day13.api.TurnHandler;
import com.learning.day13.model.TurnResult;
import com.learning.day7.GuessRound;
import com.learning.day7.SecretWord;

public class GameSession implements TurnHandler {
    private final GuessRound currentRound;
    private boolean isQuited = false;

    public GameSession(String secret, int maxMistakes) {
        currentRound = new GuessRound(new SecretWord(secret), maxMistakes);
    }

    public String display() {
        return currentRound.display();
    }

    public String history() {
        return currentRound.history();
    }

    public int mistakesLeft() {
        return currentRound.mistakesLeft();
    }

    @Override
    public TurnResult playTurn(String move) {
        if (isFinished()) {
            throw new IllegalStateException("You can't guess because you're out of the game");
        }
        if (move == null) {
            isQuited = true;
            return TurnResult.EOF;
        }
        if (move.equals("/q")) {
            isQuited = true;
            return TurnResult.QUIT;
        }
        if (move.length() != 1 || move.charAt(0) < 'A' || move.charAt(0) > 'Z') {
            return TurnResult.INVALID;
        }
        switch (currentRound.guess(move.charAt(0))) {
            case (-1):
                return TurnResult.REPEAT;
            case (0):
                return currentRound.isOver() ? TurnResult.LOSS : TurnResult.MISS;
            default:
                return currentRound.isOver() ? TurnResult.WIN : TurnResult.HIT;
        }
    }

    @Override
    public boolean isFinished() {
        return currentRound.isOver() || isQuited;
    }
}
