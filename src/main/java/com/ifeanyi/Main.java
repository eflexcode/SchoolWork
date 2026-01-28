package com.ifeanyi;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int randNum = new Random().nextInt(1, 100);
        doGuess(randNum);

        doLoopPrint();

    }

    private static void printHorizontalLine() {
        System.out.print("+");
        for (int i = 0; i <= 20; i++) {

            if (i == 10) {
                System.out.print("+");
            } else {
                System.out.print("-");
            }

        }
        System.out.println("+");
    }

    private static void printVerticalLine() {
        for (int i = 0; i <= 10; i++) {
            System.out.print("|");
            for (int e = 0; e <= 20; e++) {
                System.out.print(" ");
            }
            System.out.println("|");
        }
    }

    private static void doLoopPrint() {

        printHorizontalLine();
        printVerticalLine();
        printHorizontalLine();
        printVerticalLine();
        printHorizontalLine();

    }

    public static void doGuess(int rand) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Guess the random number");

        String guessedInput = scanner.next();
        int guessedNum = 0;

        try {
            guessedNum = Integer.parseInt(guessedInput);
        } catch (Exception e) {
            System.out.println("User input zero or character program exit");
            System.exit(0);
        }

        if (guessedNum == rand) {
            System.out.println("Random number gotten");
        } else if (guessedNum == 0) {
            System.out.println("User input is zero or character program exit");
            System.exit(0);
        }

        doGuess(rand);

    }
}