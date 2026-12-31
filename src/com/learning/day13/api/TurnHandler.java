package com.learning.day13.api;

import com.learning.day13.model.TurnResult;

public interface TurnHandler {
    TurnResult playTurn(String move);
    boolean isFinished();
}
