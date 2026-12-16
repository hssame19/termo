package com.hssame19.termo;

import com.hssame19.termo.service.Game;
import com.hssame19.termo.service.CurrentGuessStatus;
import com.hssame19.termo.service.WordList;
import java.util.Scanner;

public class Main {

    public static void print(Game game, CurrentGuessStatus[] current) {
        for(int i = 0; i < current.length; i++)     {
            switch (current[i]){
                case CurrentGuessStatus.CORRECT:
                    System.out.print("[" + (game.getAnswer().substring(i, i + 1)).toUpperCase() + "] ");
                    continue;
                case CurrentGuessStatus.PRESENT:
                    System.out.print("[?] ");
                    continue;
                case CurrentGuessStatus.ABSENT:
                    System.out.print("[*] ");
            }
        }
        System.out.println("\n(Attempts left: " + game.getAttempts() + ")\n");
    }

    public static void main(String[] args) {

        WordList wordList = new WordList();

        String answer = wordList.getWord();
        String guess;
        int attemptsUsed = 0;

        boolean suddenExit = false;

        Scanner scanner = new Scanner(System.in);

        Game game = new Game(answer, wordList);

        int startingAttempts = game.getAttempts();

        System.out.println(".: Word Game (" + answer.length() + " letters) :.\n");

        do {
            System.out.print("Your guess: ");

            if(scanner.hasNextLine()) {
                guess = scanner.nextLine().trim();
            } else {
                suddenExit = true;
                break;
            }

            if(guess.length() != answer.length()) {
                System.out.println("Guess must have " + answer.length() + " letters.");
                System.out.println();
                continue;
            }

            try {
                print(game, game.evalGuess(guess));
                attemptsUsed++;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + "\n");
            }

        } while (!game.isWon() && !game.isLost());

        if(game.isWon()) {
            int attemptsDifference = startingAttempts - attemptsUsed;

            if(attemptsDifference == (startingAttempts - 1)) {
                System.out.println("First try!");
            } else if(attemptsDifference == 0) {
                System.out.println("Phew...");
            } else {
                System.out.println("Nice!");
            }
        } else if(suddenExit) {
            System.out.println("End of stream.");
        } else {
            System.out.println("Better luck next time... the answer was: " + answer.toUpperCase());
        }
    }
}
