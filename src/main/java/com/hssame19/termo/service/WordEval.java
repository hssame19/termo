package com.hssame19.termo.service;

import java.util.HashMap;

public class WordEval {

    private void buildLetterFreqMap(HashMap<Character, Integer> letterFrequency, String word) {
        for (int i = 0; i < word.length(); i++) {
            if (letterFrequency.containsKey(word.charAt(i))) {
                letterFrequency.put(word.charAt(i), letterFrequency.get(word.charAt(i)) + 1);
            } else {
                letterFrequency.put(word.charAt(i), 1);
            }
        }
    }

    private void splitWord(char[] wordArray, String word) {
        for (int i = 0; i < word.length(); i++) {
            wordArray[i] = word.charAt(i);
        }
    }

    public char[] compareWords(String guess, String answer) {

        HashMap<Character, Integer> letterFrequency = new HashMap<Character, Integer>();
        char[] guessArray = new char[6];
        char[] answerArray = new char[6];
        char[] colors = new char[6];
        char[] attempt = new char[6];

        for (int i = 0; i < colors.length; i++) {
            colors[i] = 'C';
        }

        buildLetterFreqMap(letterFrequency, answer);

        splitWord(guessArray, guess);
        splitWord(answerArray, answer);

        for (int i = 0; i < guessArray.length; i++) {
            if (guessArray[i] == answerArray[i]) {
                if (letterFrequency.get(guessArray[i]) > 1) {
                    letterFrequency.put(guessArray[i], letterFrequency.get(guessArray[i]) - 1);
                } else if (letterFrequency.get(guessArray[i]) == 1) {
                    letterFrequency.remove(guessArray[i]);
                }
                colors[i] = 'V';
            }
        }

        for (int i = 0; i < guessArray.length; i++) {
            if (colors[i] == 'V') {
                continue;
            }

            if (!letterFrequency.containsKey(guessArray[i])) {
                colors[i] = 'C';
            }

            if (letterFrequency.containsKey(guessArray[i])) {
                if (letterFrequency.get(guessArray[i]) == 1) {
                    letterFrequency.remove(guessArray[i]);
                } else if (letterFrequency.get(guessArray[i]) > 1) {
                    letterFrequency.put(guessArray[i], letterFrequency.get(guessArray[i]) - 1);
                }
                colors[i] = 'A';
            }
        }

        for (int i = 0; i < colors.length; i++) {
            switch (colors[i]) {
                case 'C':
                    attempt[i] = '*';
                    continue;
                case 'V':
                    attempt[i] = guessArray[i];
                    continue;
                case 'A':
                    attempt[i] = '?';
            }
        }
        return attempt;
    }
}

