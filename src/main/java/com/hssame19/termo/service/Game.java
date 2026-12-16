package com.hssame19.termo.service;

public class Game {

    public Game(String answer, WordList wordList) {
        this.answer = answer;
        this.wordList = wordList;
    }

    private final WordEval wordEval = new WordEval();

    private final WordList wordList;

    private final String answer;
    private int attempts = 6;
    private boolean won = false;
    private boolean lost = false;

    private boolean winCheck(CurrentGuessStatus[] current) {
        for (var status : current) {
            if (status != CurrentGuessStatus.CORRECT) {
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

    public String getAnswer() {
        return this.answer;
    }

    public CurrentGuessStatus[] evalGuess(String guess) {

        if (this.lost || this.won) throw new IllegalStateException("Game is over.");
        if (!wordList.isWord(guess)) throw new IllegalArgumentException("Not in word list.");

        CurrentGuessStatus[] current = wordEval.compareWords(guess, this.answer);

        if (winCheck(current)) {
            this.won = true;
        } else {
            if (attempts == 1) {
                this.lost = true;
            }
        }
        attempts--;
        return current;
    }
}
