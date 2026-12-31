package com.learning.day8;

import com.learning.day7.*;
import com.learning.day9.RoundLog;

import java.util.Locale;
import java.util.Scanner;

public class HangmanApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        play(scanner, "Helicopter", 3);
        scanner.close();
    }

    public static void play(Scanner input, String secret, int maxMistakes, RoundLog log) {
        if (log == null) {
            System.out.println("Введен неверный аргумент!");
            System.out.println("Исправьте ошибку и перезапустите приложение!");
            return;
        }
        gameLoop(input, secret, maxMistakes, log);
    }

    private static void gameLoop(Scanner input, String secret, int maxMistakes, RoundLog log) {
        try {
            SecretWord secretWord = new SecretWord(secret);
            GuessRound round = new GuessRound(secretWord, maxMistakes);
            MoveReader reader = new MoveReader(input);
            RoundController controller = new RoundController(round, reader);
            displayStartScreen();
            while (!controller.isFinished()) {
                displayStepScreen(round);
                String turnResult = controller.playTurn();
                if (log != null) {
                    log.record(turnResult, round);
                }
                displayTurnResult(turnResult, secret, maxMistakes, round);
            }
        } catch (IllegalArgumentException error) {
            System.out.println("Введен неверный аргумент!");
            System.out.println("Исправьте ошибку и перезапустите приложение!");
        }
    }

    public static void play(Scanner input, String secret, int maxMistakes) {
        gameLoop(input, secret, maxMistakes, null);
    }

    private static void displayStartScreen() {
        System.out.println("==============================");
        System.out.println("           ВИСЕЛИЦА");
        System.out.println("==============================");
        System.out.println("Отгадай загаданное слово.");
        System.out.println("Вводи по одной английской букве.");
        System.out.println("Для выхода введи /q.");
        System.out.println();
    }

    private static void displayStepScreen(GuessRound round) {
        System.out.println("Слово: " + makeStringPretty(round.display()));
        System.out.println("Осталось ошибок: " + round.mistakesLeft());
        System.out.println("Использованные буквы: " + makeStringPretty(round.history()));
        System.out.println();
        System.out.print("Введите букву: ");

    }
    private static void displayTurnResult(String turnResult, String secret, int maxMistakes, GuessRound round) {
        System.out.println();
        System.out.println();
        switch (turnResult) {
            case "LOSS":
                System.out.println("==============================");
                System.out.println("        Вы проиграли!");
                System.out.println("==============================");
                System.out.println("Загаданное слово: " + secret.toUpperCase(Locale.ROOT));
                System.out.println("Ваша маска: " + makeStringPretty(round.display()));
                System.out.println("Допущено ошибок: " + maxMistakes);
                System.out.println("Использованные буквы: " + makeStringPretty(round.history()));
                break;
            case "WIN":
                System.out.println("==============================");
                System.out.println("         Вы победили!");
                System.out.println("==============================");
                System.out.println("Загаданное слово: " + secret.toUpperCase(Locale.ROOT));
                System.out.println("Допущено ошибок: " + (maxMistakes - round.mistakesLeft()));
                System.out.println("Использованные буквы: " + makeStringPretty(round.history()));
                break;
            case "EOF":
                System.out.println("==============================");
                System.out.println("       Завершение ввода");
                System.out.println("==============================");
                break;
            case "QUIT":
                System.out.println("==============================");
                System.out.println(" Добровольное завершение игры");
                System.out.println("==============================");
                break;
            case "INVALID":
                System.out.println("      Неправильный ввод!       \n" +
                        "Только одна латинская буква A-Z\n" +
                        "      без учета регистра         ");
                break;
            case "REPEAT":
                System.out.println("!!  Эта буква уже вводилась  !!");
                break;
            case "MISS":
                System.out.println("=======Такой буквы нет!=======");
                break;
            case "HIT":
                System.out.println("=======Буква угадана!=========");
                break;
        }
    }

    private static String makeStringPretty(String rawString) {
        StringBuilder prettyString = new StringBuilder();
        for (int i = 0; i < rawString.length(); i++) {
            prettyString.append(rawString.charAt(i));
            if (i != rawString.length() - 1) {
                prettyString.append(' ');
            }
        }
        return prettyString.toString();
    }
}