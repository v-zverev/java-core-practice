package com.learning.day8;

import java.util.Scanner;
import com.learning.day7.*;

public class Day8Test {
    public static void main(String[] args) {
        //testMoveReader();
        testRoundController();
    }

    private static void testRoundController() {
        playAllRound("JAVA", 2, "a\nx\nX\nxx\nj\nv\nz");
        playAllRound("JAVA", 2, "x\nx\n1\ny\nj");
        playAllRound("baNanA", 3, "a\n/q\nb");
        playAllRound("JAVA", 2, "a\nj");
        playAllRound("J", 2, "j\nj");
        playAllRound("Q", 2, "/q\nq");
        playAllRound("AAAAAAAAAAaaaaaaa", 1, "AA\na");
    }

    private static void playAllRound(String secretWord, int maxMistakes, String source) {
        SecretWord word = new SecretWord(secretWord);
        GuessRound round = new GuessRound(word, maxMistakes);
        Scanner scanner = new Scanner(source);
        MoveReader reader = new MoveReader(scanner);
        RoundController controller = new RoundController(round, reader);
        int counter = 1;
        while (scanner.hasNext()) {
            try {
                stepDisplay(counter, controller, round);
            } catch (IllegalStateException error) {
                System.out.println("ERROR!");
                System.out.println(error);
                System.out.println("ERROR!");
                break;
            }
            counter++;
        }
        System.out.print("Still was in the scanner: ");
        while (scanner.hasNext()) {
            System.out.print(scanner.next() + " ");
        }
        System.out.println();
        try {
            stepDisplay(counter + 1, controller, round);
        } catch (IllegalStateException error) {
            System.out.println(error);
        }
    }

    private static void stepDisplay(int step, RoundController controller, GuessRound round) {
        System.out.println();
        System.out.println("***** Step " + step + " *****");
        System.out.println("Result: " + controller.playTurn());
        System.out.println("Mask: " + round.display());
        System.out.println("Mistakes left: " + round.mistakesLeft());
        System.out.println("History: " + round.history());
        System.out.println("Quited?: " + controller.isFinished());
        System.out.println("Round is over? " + round.isOver());
    }

    private static void testMoveReader() {
        Scanner scanner1 = new Scanner("a\n\nq\n/Q\nab");
        MoveReader reader1 = new MoveReader(scanner1);
        System.out.println(reader1.readMove());
        System.out.println(reader1.readMove());
        System.out.println(reader1.readMove());
        System.out.println(reader1.readMove());
        System.out.println(reader1.readMove());
        System.out.println(reader1.readMove());
        System.out.println(reader1.readMove());
        scanner1.close();
        try {
            new MoveReader(null);
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        Scanner scanner2 = new Scanner(" \n  \n");
        MoveReader reader2 = new MoveReader(scanner2);
        System.out.println(reader2.readMove());
        System.out.println(reader2.readMove());
        System.out.println(reader2.readMove());
        System.out.println(reader2.readMove());
        scanner2.close();
        Scanner scanner3 = new Scanner(System.in);
        MoveReader reader3 = new MoveReader(scanner3);
        System.out.println(reader3.readMove());
        System.out.println(reader3.readMove());
        System.out.println(reader3.readMove());
        scanner3.close();
    }
}
