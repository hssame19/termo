package com.hssame19.termo.service;

public class Game {

    public Game(String answer) {
        this.answer = answer;
    }

    private final WordEval wordEval = new WordEval();

    private final String answer;
    private int attempts = 6;
    private boolean won = false;
    private boolean lost = false;

    private boolean winCheck(CurrentGuessStatus[] current) {
        for(var status : current) {
            if(status != CurrentGuessStatus.CORRECT) {
                return false;
            }
        }
        return true;
    }

    public boolean isWon() {
        return won;
    }

    public boolean isLost() {
        return this.lost;
    }

    public int getAttempts() {
        return this.attempts;
    }

    public CurrentGuessStatus[] evalGuess(String guess) {
        CurrentGuessStatus[] current;
        if(!this.lost && !this.won) {
            current = wordEval.compareWords(guess, this.answer);

            if(winCheck(current)) {
                this.won = true;
            } else {
                if(attempts == 1) {
                    this.lost = true;
                }
            }
            attempts--;
            return current;
        } else {
            throw new IllegalStateException("Game is over.");
        }
    }
}
