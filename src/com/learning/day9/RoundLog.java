package com.learning.day9;

import com.learning.day7.GuessRound;

public class RoundLog {
    private final StringBuilder logs;
    private int logsCounter;

    public RoundLog() {
        logs = new StringBuilder();
    }

    public void record(String result, GuessRound round) {
        if ((result == null || round == null)
                        || (!result.equals("HIT")
                        && !result.equals("MISS")
                        && !result.equals("WIN")
                        && !result.equals("LOSS")
                        && !result.equals("INVALID")
                        && !result.equals("REPEAT")
                        && !result.equals("QUIT")
                        && !result.equals("EOF"))) {
            throw new IllegalArgumentException("Turn result and round can't be NULL, and result must be equal to standard results");
        }
        if (logsCounter != 0) {
            logs.append('\n');
        }
        logs.append(result)
                .append("|")
                .append(round.display())
                .append("|")
                .append(round.history())
                .append("|")
                .append(round.mistakesLeft());
        logsCounter++;
    }
    public int size() {
        return logsCounter;
    }

    public String snapshot() {
        return logs.toString();
    }
}
