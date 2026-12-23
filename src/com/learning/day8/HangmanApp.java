package com.learning.day8;

import com.learning.day7.*;

import java.util.Locale;
import java.util.Scanner;

public class HangmanApp {
    private static SecretWord secretWord = null;
    private static GuessRound round = null;
    private static MoveReader reader = null;
    private static RoundController controller = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        play(scanner, "Helicopter", 3);
        scanner.close();
    }

    public static void play(Scanner input, String secret, int maxMistakes) {
        if (!checkArguments(input, secret, maxMistakes)) {
            System.out.println("Исправьте ошибку и перезапустите приложение!");
            return;
        }
        displayStartScreen();
        while (!controller.isFinished()) {
            displayStepScreen(secret, maxMistakes);
        }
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

    private static void displayStepScreen(String secret, int maxMistakes) {
        String currentWordMask = makeStringPretty(round.display());
        String currentHistory = makeStringPretty(round.history());

        System.out.println("Cлово: " + currentWordMask);
        System.out.println("Осталось ошибок: " + round.mistakesLeft());
        System.out.println("Использованные буквы: " + currentHistory);
        System.out.println();
        System.out.print("Введите букву: ");
        String turnResult = controller.playTurn();
        System.out.println();
        System.out.println();
        switch (turnResult) {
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
            case "WIN":
                System.out.println("==============================");
                System.out.println("         Вы победили!");
                System.out.println("==============================");
                System.out.println("Загаданное слово: " + secret.toUpperCase(Locale.ROOT));
                System.out.println("Допущено ошибок: " + (maxMistakes - round.mistakesLeft()));
                System.out.println("Использованные буквы: " + makeStringPretty(round.history()));
                break;
            case "LOSS":
                System.out.println("==============================");
                System.out.println("        Вы проиграли!");
                System.out.println("==============================");
                System.out.println("Загаданное слово: " + secret.toUpperCase(Locale.ROOT));
                System.out.println("Ваша маска: " + currentWordMask);
                System.out.println("Допущено ошибок: " + (maxMistakes));
                System.out.println("Использованные буквы: " + makeStringPretty(round.history()));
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
            if(i != rawString.length() - 1) {
                prettyString.append(' ');
            }
        }
        return prettyString.toString();
    }

    private static boolean checkArguments(Scanner input, String secret, int maxMistakes) {
        try {
            secretWord = new SecretWord(secret);
            round = new GuessRound(secretWord, maxMistakes);
            reader = new MoveReader(input);
            controller = new RoundController(round, reader);
        } catch (IllegalArgumentException error) {
            System.out.println("Введен неверный аргумент!");
            return false;
        }
        return true;
    }
}
