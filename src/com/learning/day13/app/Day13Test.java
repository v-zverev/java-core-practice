package com.learning.day13.app;

import com.learning.day13.api.TurnHandler;
import java.util.Scanner;
import com.learning.day13.game.GameSession;
import com.learning.day13.model.TurnResult;
import com.learning.day8.MoveReader;

public class Day13Test {
    public static void main(String[] args) {
        printGameSessionTest();
    }

    public static void printEnumTest() {
        String separator = "=".repeat(15);
        for (TurnResult result : TurnResult.values()) {
            System.out.println(separator);
            System.out.println("Результат: " + result);
            System.out.println("Добавляет букву в историю: " + result.isNewGuess());
            System.out.println("Является завершающим: " + result.isTerminal());
        }
        System.out.println(separator + "\nПроверка метода fromCode():");
        System.out.println("Из кода \"WIN\": " + TurnResult.fromCode("WIN"));
        System.out.println("Из кода \"WIN\" через конструктор: " + TurnResult.fromCode(new String ("WIN")));
        System.out.println("Из кода \"QUIT\": " + TurnResult.fromCode("QUIT"));
        System.out.println("Из кода \"REPEAT\": " + TurnResult.fromCode("REPEAT"));
    }

    public static void printGameSessionTest() {
        GameSession gs = new GameSession("JAVA", 2);
        processTurn(gs, gs, "A");
        processTurn(gs, gs, "A");
        processTurn(gs, gs, "");
        processTurn(gs, gs, "X");
        processTurn(gs, gs, "J");
        processTurn(gs, gs, "V");
        Scanner sc = new Scanner("a\na\n!\nx\nj\nv\nz");
        MoveReader mv = new MoveReader(sc);
        GameSession gs1 = new GameSession("JAVA", 2);
        processTurn(gs1, gs1, mv.readMove());
        processTurn(gs1, gs1, mv.readMove());
        processTurn(gs1, gs1, mv.readMove());
        processTurn(gs1, gs1, mv.readMove());
        processTurn(gs1, gs1, mv.readMove());
        processTurn(gs1, gs1, mv.readMove());
        System.out.println(sc.nextLine());
        sc.close();
    }

    public static void processTurn(TurnHandler handler, GameSession session, String move) {
        System.out.println("=".repeat(15));
        System.out.println("Ход: " + move);
        System.out.println("Результат хода: " + handler.playTurn(move));
        System.out.println("Маска: " + session.display());
        System.out.println("Осталось ошибок: " + session.mistakesLeft());
    }
}
