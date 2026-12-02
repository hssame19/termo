package com.hssame19.termo;

import com.hssame19.termo.service.WordEval;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        WordEval wordEval = new WordEval();
        char[] display = wordEval.compareWords("EERIER", "THERES");
        for(char character : display) {
            System.out.print(character);
        }
    }
}
