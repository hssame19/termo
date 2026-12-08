package com.hssame19.termo.model;

import com.hssame19.termo.service.CurrentGuessStatus;
import com.hssame19.termo.service.WordEval;

public class Game {

    private String answer;
    private boolean won = false;

    public boolean getWon() {
        return this.won;
    }

    public Game(String answer) {
        this.answer = answer;
    }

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
            if(status != CurrentGuessStatus.CORRECT) {
                return false;
            }
        }
        return true;
    }

    WordEval wordEval = new WordEval();
    private int attempts = 6;

    public int getAttempts() {
        return this.attempts;
    }

    public void evalGuess(String guess, String answer) {
        CurrentGuessStatus[] current = new CurrentGuessStatus[guess.length()];
        current = wordEval.compareWords(guess, answer);

        if(winCheck(current)) {
            won = true;
        }

        print(current, guess);

        attempts--;
    }

}
