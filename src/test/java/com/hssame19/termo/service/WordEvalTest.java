package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WordEvalTest {
    @Test
    public void duplicateLetters() {
        WordEval wordEval = new WordEval();
        char[] expected = {'?', '*', '?', '*', 'E', '*'};
        assertArrayEquals(expected, wordEval.compareWords("EERIER", "THERES"));
    }

    @Test
    public void allCorrect() {
        WordEval wordEval = new WordEval();
        char[] expected = {'A', 'P', 'P', 'L', 'E', 'S'};
        assertArrayEquals(expected, wordEval.compareWords("APPLES", "APPLES"));
    }

    @Test
    public void allWrong() {
        WordEval wordEval = new WordEval();
        char[] expected = {'*', '*', '*', '*', '*', '*'};
        assertArrayEquals(expected, wordEval.compareWords("CROUCH", "APPLES"));
    }

    @Test
    public void allMisplaced() {
        WordEval wordEval = new WordEval();
        char[] expected = {'?', '?', '?', '?', '?', '?'};
        assertArrayEquals(expected, wordEval.compareWords("APPLES", "SELPPA"));
    }
}