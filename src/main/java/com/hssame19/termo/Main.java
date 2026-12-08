package com.hssame19.termo;

import com.hssame19.termo.model.Game;
import com.hssame19.termo.service.CurrentGuessStatus;
import com.hssame19.termo.service.WordEval;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String answer = "apples";
        String guess;

        Game game = new Game(answer);

        System.out.println(".: Word Game (" + answer.length() + " letters) :.\n");

        do {
            System.out.print("Your guess: ");
            guess = scanner.nextLine();

            if(guess.length() != answer.length()) {
                System.out.println("Guess must have " + answer.length() + " letters.");
                System.out.println();
                continue;
            }

            game.evalGuess(guess, answer);

        } while (game.getWon());

        if(game.getWon()) {
            switch (game.getAttempts()) {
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
