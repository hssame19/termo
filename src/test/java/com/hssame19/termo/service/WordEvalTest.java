package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class WordEvalTest {
    @Test
    public void duplicateLetters() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {CurrentGuessStatus.PRESENT, CurrentGuessStatus.ABSENT, CurrentGuessStatus.PRESENT, CurrentGuessStatus.ABSENT, CurrentGuessStatus.CORRECT, CurrentGuessStatus.ABSENT};
        assertArrayEquals(expected, wordEval.compareWords("EERIER", "THERES"));
    }

    @Test
    public void allCorrect() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = new CurrentGuessStatus[6];
        Arrays.fill(expected, CurrentGuessStatus.CORRECT);
        assertArrayEquals(expected, wordEval.compareWords("APPLES", "APPLES"));
    }

    @Test
    public void allWrong() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = new CurrentGuessStatus[6];
        Arrays.fill(expected, CurrentGuessStatus.ABSENT);
        assertArrayEquals(expected, wordEval.compareWords("CROUCH", "APPLES"));
    }

    @Test
    public void allMisplaced() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = new CurrentGuessStatus[6];
        Arrays.fill(expected, CurrentGuessStatus.PRESENT);
        assertArrayEquals(expected, wordEval.compareWords("APPLES", "SELPPA"));
    }

    @Test
    public void inputLengthNotEqualAnswerLength() {
        WordEval wordEval = new WordEval();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> wordEval.compareWords("APPLE", "APPLES"));

        assertEquals("Answer's length differs from guess' length.", exception.getMessage());
    }

    @Test
    public void fiveLetterWord() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {CurrentGuessStatus.ABSENT, CurrentGuessStatus.CORRECT, CurrentGuessStatus.CORRECT, CurrentGuessStatus.ABSENT, CurrentGuessStatus.PRESENT};
        assertArrayEquals(expected, wordEval.compareWords("train", "crane"));
    }

    @Test
    public void twoCallsOnTheSameObject() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {CurrentGuessStatus.ABSENT, CurrentGuessStatus.CORRECT, CurrentGuessStatus.CORRECT, CurrentGuessStatus.ABSENT, CurrentGuessStatus.PRESENT};
        assertArrayEquals(expected, wordEval.compareWords("train", "crane"));
        CurrentGuessStatus[] expected2 = {CurrentGuessStatus.ABSENT, CurrentGuessStatus.PRESENT, CurrentGuessStatus.ABSENT, CurrentGuessStatus.PRESENT, CurrentGuessStatus.ABSENT};
        assertArrayEquals(expected2, wordEval.compareWords("block", "chill"));
    }

    @Test
    public void greensResolvedBeforeYellows() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {CurrentGuessStatus.ABSENT, CurrentGuessStatus.CORRECT, CurrentGuessStatus.CORRECT, CurrentGuessStatus.CORRECT, CurrentGuessStatus.CORRECT};
        assertArrayEquals(expected, wordEval.compareWords("EXXXE", "XXXXE"));
    }

    @Test
    public void caseNormalization() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = new CurrentGuessStatus[6];
        Arrays.fill(expected, CurrentGuessStatus.CORRECT);
        assertArrayEquals(expected, wordEval.compareWords("apples", "APPLES"));
    }
}