package com.hssame19.termo.service;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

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

    private String normalize(String word) {
        word = Normalizer.normalize(word, Normalizer.Form.NFD);
        word = word.replaceAll("\\p{M}", "");
        word = word.toUpperCase(Locale.ROOT);
        return word;
    }

    public CurrentGuessStatus[] compareWords(String guess, String answer) {

        guess = normalize(guess);

        answer = answer.toUpperCase(Locale.ROOT);

        if(guess.length() != answer.length()) {
            throw new IllegalArgumentException("Answer's length differs from guess' length.");
        }

        CurrentGuessStatus[] currentGuess = new CurrentGuessStatus[answer.length()];

        HashMap<Character, Integer> letterFrequency = new HashMap<>();

        Arrays.fill(currentGuess, CurrentGuessStatus.ABSENT);

        buildLetterFreqMap(letterFrequency, answer);

        for (int i = 0; i < guess.length(); i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                if (letterFrequency.get(guess.charAt(i)) > 1) {
                    letterFrequency.put(guess.charAt(i), letterFrequency.get(guess.charAt(i)) - 1);
                } else if (letterFrequency.get(guess.charAt(i)) == 1) {
                    letterFrequency.remove(guess.charAt(i));
                }
                currentGuess[i] = CurrentGuessStatus.CORRECT;
            }
        }

        for (int i = 0; i < guess.length(); i++) {
            if (currentGuess[i] == CurrentGuessStatus.CORRECT) {
                continue;
            }

            if (letterFrequency.containsKey(guess.charAt(i))) {
                if (letterFrequency.get(guess.charAt(i)) == 1) {
                    letterFrequency.remove(guess.charAt(i));
                } else if (letterFrequency.get(guess.charAt(i)) > 1) {
                    letterFrequency.put(guess.charAt(i), letterFrequency.get(guess.charAt(i)) - 1);
                }
                currentGuess[i] = CurrentGuessStatus.PRESENT;
            }
        }

        return currentGuess;
    }
}

