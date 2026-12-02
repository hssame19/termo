package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WordEvalTest {
    @Test
    public void duplicateLetters() throws IllegalAccessException {
        WordEval wordEval = new WordEval();
        char[] expected = {'?', '*', '?', '*', 'E', '*'};
        assertArrayEquals(expected, wordEval.compareWords("EERIER", "THERES"));
    }

    @Test
    public void allCorrect() throws IllegalAccessException {
        WordEval wordEval = new WordEval();
        char[] expected = {'A', 'P', 'P', 'L', 'E', 'S'};
        assertArrayEquals(expected, wordEval.compareWords("APPLES", "APPLES"));
    }

    @Test
    public void allWrong() throws IllegalAccessException {
        WordEval wordEval = new WordEval();
        char[] expected = {'*', '*', '*', '*', '*', '*'};
        assertArrayEquals(expected, wordEval.compareWords("CROUCH", "APPLES"));
    }

    @Test
    public void allMisplaced() throws IllegalAccessException {
        WordEval wordEval = new WordEval();
        char[] expected = {'?', '?', '?', '?', '?', '?'};
        assertArrayEquals(expected, wordEval.compareWords("APPLES", "SELPPA"));
    }

    @Test
    public void inputLengthNotEqualAnswerLength() throws IllegalAccessException {
        WordEval wordEval = new WordEval();
        char[] expected = {'?', '?', '?', '?', '?', '?'};
        IllegalAccessException exception = assertThrows(IllegalAccessException.class,
                () -> wordEval.compareWords("APPLE", "APPLES"));

        assertEquals("Número de caracteres da resposta difere do número de caracteres do palpite.", exception.getMessage());
    }
}