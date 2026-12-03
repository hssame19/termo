package com.hssame19.termo;

import com.hssame19.termo.service.CurrentGuessStatus;
import com.hssame19.termo.service.WordEval;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        String rawGuess = "eerier";
        String rawAnswer = "apples";
        String guess = rawGuess.toUpperCase();
        String answer = rawAnswer.toUpperCase();

        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] cgs;

        cgs = wordEval.compareWords(guess.toUpperCase(), answer.toUpperCase());
    }
}
