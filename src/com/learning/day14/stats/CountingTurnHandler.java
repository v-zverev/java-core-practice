package com.learning.day14.stats;

import com.learning.day13.api.TurnHandler;
import com.learning.day13.model.TurnResult;

public class CountingTurnHandler implements TurnHandler {
    private final TurnHandler handler;
    private final TurnStats turnStats = new TurnStats();

    public CountingTurnHandler(TurnHandler handler) {
        if (handler == null || handler.isFinished()) {
            throw new IllegalArgumentException("Handler can't be NULL or finished");
        }
        this.handler = handler;
    }

    @Override
    public TurnResult playTurn(String move) {
        TurnResult result = handler.playTurn(move);
        turnStats.record(result);
        return result;
    }

    @Override
    public boolean isFinished() {
        return handler.isFinished();
    }

    public int turns() {
        return turnStats.turns();
    }

    public int newGuesses() {
        return turnStats.newGuesses();
    }

    public TurnResult terminalResult() {
        return turnStats.terminalResult();
    }
}
