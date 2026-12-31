package com.learning.day14.app;

import com.learning.day13.api.TurnHandler;
import com.learning.day13.game.GameSession;
import com.learning.day14.stats.CountingTurnHandler;

public class Day14Test {
    public static void main(String[] args) {
        GameSession session = new GameSession("JAVA", 2);
        CountingTurnHandler handler = new CountingTurnHandler(session);
        String[] moves = {"A", "A", "", "X", "J", "V", "Z"};
        runGame(handler, moves);
        System.out.println("Количество ходов: " + handler.turns());
        System.out.println("Количество новых букв: " + handler.newGuesses());
        System.out.println("Текущий результат: " + handler.terminalResult());
        System.out.println("Партия закончилась?: " + handler.isFinished());
    }

    public static void runGame(TurnHandler handler, String[] moves) {
        for (String move : moves) {
            handler.playTurn(move);
            if (handler.isFinished()) {
                break;
            }
        }
    }
}
