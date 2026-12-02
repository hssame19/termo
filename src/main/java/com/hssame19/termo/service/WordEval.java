package com.hssame19.termo.service;

import java.util.Arrays;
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

    public char[] compareWords(String guess, String answer) throws IllegalAccessException {

        if(guess.length() != answer.length()) {
            throw new IllegalAccessException("Número de caracteres da resposta difere do número de caracteres do palpite.");
        }

        HashMap<Character, Integer> letterFrequency = new HashMap<>();
        char[] colors = new char[answer.length()];
        char[] attempt = new char[answer.length()];

        Arrays.fill(colors, 'C');

        buildLetterFreqMap(letterFrequency, answer);

        for (int i = 0; i < guess.length(); i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                if (letterFrequency.get(guess.charAt(i)) > 1) {
                    letterFrequency.put(guess.charAt(i), letterFrequency.get(guess.charAt(i)) - 1);
                } else if (letterFrequency.get(guess.charAt(i)) == 1) {
                    letterFrequency.remove(guess.charAt(i));
                }
                colors[i] = 'V';
            }
        }

        for (int i = 0; i < guess.length(); i++) {
            if (colors[i] == 'V') {
                continue;
            }

            if (letterFrequency.containsKey(guess.charAt(i))) {
                if (letterFrequency.get(guess.charAt(i)) == 1) {
                    letterFrequency.remove(guess.charAt(i));
                } else if (letterFrequency.get(guess.charAt(i)) > 1) {
                    letterFrequency.put(guess.charAt(i), letterFrequency.get(guess.charAt(i)) - 1);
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
                    attempt[i] = guess.charAt(i);
                    continue;
                case 'A':
                    attempt[i] = '?';
            }
        }
        return attempt;
    }
}

