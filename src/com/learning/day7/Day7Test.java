package com.learning.day7;

public class Day7Test {
    public static void main(String[] args) {
        //testSecretWord();
        //testWordMask();
        testGuessRound();
    }

    public static void testGuessRound() {
        GuessRound round1 = new GuessRound(new SecretWord("JAVA"), 2);
        System.out.println(round1.display());
        System.out.println(round1.history());
        System.out.println(round1.mistakesLeft());
        System.out.println(round1.isOver());
        System.out.println("|||||");
        System.out.println(round1.guess('a'));
        System.out.println(round1.display());
        System.out.println(round1.history());
        System.out.println(round1.mistakesLeft());
        System.out.println(round1.isOver());
        System.out.println("|||||");
        System.out.println(round1.guess('x'));
        System.out.println(round1.display());
        System.out.println(round1.history());
        System.out.println(round1.mistakesLeft());
        System.out.println(round1.isOver());
        System.out.println("|||||");
        System.out.println(round1.guess('X'));
        System.out.println(round1.display());
        System.out.println(round1.history());
        System.out.println(round1.mistakesLeft());
        System.out.println(round1.isOver());
        System.out.println("|||||");
        System.out.println(round1.guess('j'));
        System.out.println(round1.display());
        System.out.println(round1.history());
        System.out.println(round1.mistakesLeft());
        System.out.println(round1.isOver());
        System.out.println("|||||");
        System.out.println(round1.guess('v'));
        System.out.println(round1.display());
        System.out.println(round1.history());
        System.out.println(round1.mistakesLeft());
        System.out.println(round1.isOver());
        System.out.println("|||||");
        try {
            System.out.println(round1.guess('r'));
        } catch (IllegalStateException error) {
            System.out.println(error);
        }
        System.out.println(round1.display());
        System.out.println(round1.history());
        System.out.println(round1.mistakesLeft());
        System.out.println(round1.isOver());
        System.out.println("|||||");
        System.out.println("|New Round|");
        GuessRound round2 = new GuessRound(new SecretWord("JAVA"), 1);
        System.out.println(round2.guess('w'));
        System.out.println(round2.display());
        System.out.println(round2.history());
        System.out.println(round2.mistakesLeft());
        System.out.println(round2.isOver());
        System.out.println("|||||");
        try {
            System.out.println(round2.guess('q'));
        } catch (IllegalStateException error) {
            System.out.println(error);
        }
        try {
            GuessRound round3 = new GuessRound(new SecretWord("JAVA"), 11);
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
    }

    public static void testWordMask() {
        SecretWord sw1 = new SecretWord("BaNaNa");
        WordMask wm1 = new WordMask(sw1);
        String displaySnap = wm1.display();
        System.out.println(wm1.display());
        System.out.println(wm1.reveal('a'));
        System.out.println(wm1.display());
        System.out.println(displaySnap);
        System.out.println(wm1.reveal('a'));
        System.out.println(wm1.display());
        System.out.println(wm1.reveal('x'));
        System.out.println(wm1.display());
        System.out.println(wm1.reveal('n'));
        System.out.println(wm1.display());
        System.out.println(wm1.isSolved());
        System.out.println(wm1.reveal('B'));
        System.out.println(wm1.display());
        System.out.println(wm1.isSolved());
    }

    public static void testSecretWord() {
        SecretWord sw1 = new SecretWord("BaNaNa");
        System.out.println(sw1.length());
        System.out.println(sw1.letterAt(1));
        SecretWord sw2 = new SecretWord(new String("banana"));
        try {
            SecretWord sw3 = new SecretWord("BANANA ");
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        try {
            sw1.letterAt(-1);
        } catch (IndexOutOfBoundsException error) {
            System.out.println(error);
        }
        try {
            sw1.letterAt(6);
        } catch (IndexOutOfBoundsException error) {
            System.out.println(error);
        }
        SecretWord sw4 = new SecretWord("SS");
        try {
            System.out.println(sw4.matches("ß"));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(sw1.matches("bAnAnA"));
        char[] testChars = {83, 83};
        System.out.println(sw4.matches(String.valueOf(testChars)));
        SecretWord word = new SecretWord("KITE");
        try {
            System.out.println(word.matches("\u212AITE"));
        } catch (IllegalArgumentException error) {
            System.out.println(error);
        }
        System.out.println(sw1.matches("bAnA1A"));
        System.out.println(sw1.matches(""));
        System.out.println(sw1.matches("bA  "));
    }
}
