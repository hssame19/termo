package com.hssame19.termo;

import com.hssame19.termo.service.CurrentGuessStatus;
import com.hssame19.termo.service.WordEval;

public class Main {
    public static void main(String[] args) throws IllegalArgumentException {
        String rawGuess = "apples";
        String rawAnswer = "apples";
        String guess = rawGuess.toUpperCase();
        String answer = rawAnswer.toUpperCase();

        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] cgs;

        cgs = wordEval.compareWords(guess.toUpperCase(), answer.toUpperCase());

        for(int i = 0; i < answer.length(); i++) {
            if(cgs[i] == CurrentGuessStatus.CORRECT) {
                System.out.print("[" + guess.charAt(i) + "]");
            } else if(cgs[i] == CurrentGuessStatus.PRESENT) {
                System.out.print("[?]");
            } else if(cgs[i] == CurrentGuessStatus.ABSENT) {
                System.out.print("[*]");
            }
        }
    }
}
