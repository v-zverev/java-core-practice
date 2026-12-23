package com.learning.day8;

import com.learning.day7.*;

public class RoundController {
    private boolean stateOfRound = true;
    private final GuessRound round;
    private final MoveReader reader;
    public RoundController(GuessRound round, MoveReader reader) {
        if (round == null || reader == null) {
            throw new IllegalArgumentException("Round or reader can't be NULL");
        }
        this.round = round;
        this.reader = reader;
    }

    public String playTurn() {
        if (isFinished()) {
            throw new IllegalStateException("You can't guess because you're out of the game");
        }
        String resultOfReadMove = reader.readMove();
        if (resultOfReadMove == null) {
            stateOfRound = false;
            return "EOF";
        }
        switch (resultOfReadMove) {
            case ("/q"):
                stateOfRound = false;
                return "QUIT";
            case (""):
                return "INVALID";
            default:
                int answerResult = round.guess(resultOfReadMove.charAt(0));
                switch (answerResult) {
                    case (-1):
                        return "REPEAT";
                    case (0):
                        return round.isOver() ? "LOSS" : "MISS";
                    default:
                        return round.isOver() ? "WIN" : "HIT";
            }
        }
    }

    public boolean isFinished() {
        return !stateOfRound || round.isOver();
    }
}
