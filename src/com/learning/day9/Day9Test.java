package com.learning.day9;

import com.learning.day8.HangmanApp;
import java.util.Scanner;

public class Day9Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner("a\nx\nX\nxx\nj\nv\nz");
        RoundLog log = new RoundLog();
        HangmanApp.play(scanner, "JAVA", 2, log);
        System.out.println(log.size());
        System.out.println(log.snapshot());
        System.out.println(scanner.nextLine());
        scanner.close();

        Scanner scanner1 = new Scanner("a\n/q\nx\na\nz");
        RoundLog log1 = new RoundLog();
        RoundLog log2 = new RoundLog();
        HangmanApp.play(scanner1, "JAVA", 3, log1);
        HangmanApp.play(scanner1, "A", 3, log2);
        System.out.println(log1.size());
        System.out.println(log1.snapshot());
        System.out.println(log2.size());
        System.out.println(log2.snapshot());
        System.out.println(scanner1.nextLine());
        scanner1.close();

        Scanner scanner2 = new Scanner("a\nx\nz");
        RoundLog log3 = new RoundLog();
        HangmanApp.play(scanner2, "A", 2, log3);
        String firstSnap = log3.snapshot();
        HangmanApp.play(scanner2, "JAVA", 1, log3);
        System.out.println(log3.size());
        System.out.println(log3.snapshot());
        System.out.println(firstSnap);
        System.out.println(scanner2.nextLine());
        scanner2.close();
    }
}
