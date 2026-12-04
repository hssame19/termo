package com.hssame19.termo;

import com.hssame19.termo.service.CurrentGuessStatus;
import com.hssame19.termo.service.WordEval;

import java.util.Scanner;

public class Main {

    static void print(CurrentGuessStatus[] current, String guess) {
        for(int i = 0; i < guess.length(); i++) {
            switch (current[i]){
                case CurrentGuessStatus.CORRECT:
                    System.out.print("[" + (guess.substring(i, i + 1)).toUpperCase() + "]");
                    continue;
                case CurrentGuessStatus.PRESENT:
                    System.out.print("[?]");
                    continue;
                case CurrentGuessStatus.ABSENT:
                    System.out.print("[*]");
            }
        }
        System.out.println();
    }

    static boolean winCheck(CurrentGuessStatus[] current) {
        for(CurrentGuessStatus status : current) {
            if(status == CurrentGuessStatus.ABSENT || status == CurrentGuessStatus.PRESENT) {
                return false;
            }
        }
        return true;
    }

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean working = true;
        boolean won = false;

        String answer = "apples";
        String guess;

        int attempts = 6;

        System.out.println(".: Word Game (" + answer.length() + " letters) :.\n");

        do {
            System.out.print("Your guess: ");
            guess = scanner.nextLine();

            if(guess.length() != answer.length()) {
                System.out.println("Guess must have " + answer.length() + " letters.");
                System.out.println();
                continue;
            }

            WordEval wordEval = new WordEval();

            CurrentGuessStatus[] current;

            current = wordEval.compareWords(guess, answer);

            if(winCheck(current)) {
                working = false;
                won = true;
            }

            print(current, guess);

            attempts--;

            System.out.println("< Attempts left: " + attempts + " >");

            if(attempts == 0) {
                working = false;
            }

            System.out.println();

        } while(working);

        if(won) {
            switch (attempts) {
                case 5:
                    System.out.println("First try!");
                    break;
                case 0:
                    System.out.println("Phew...");
                    break;
                default:
                    System.out.println("Nice!");
                    break;
            }
        } else {
            System.out.println("Better luck next time... the answer was: " + answer.toUpperCase());
        }

    }
}
