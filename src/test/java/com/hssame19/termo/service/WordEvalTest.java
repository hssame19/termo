package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;
import static com.hssame19.termo.service.CurrentGuessStatus.*;

public class WordEvalTest {
    @Test
    public void duplicateLetters() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {PRESENT, ABSENT, PRESENT, ABSENT, CORRECT, ABSENT};
        assertArrayEquals(expected, wordEval.compareWords("EERIER", "THERES"));
    }

    @Test
    public void allCorrect() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = new CurrentGuessStatus[6];
        Arrays.fill(expected, CORRECT);
        assertArrayEquals(expected, wordEval.compareWords("APPLES", "APPLES"));
    }

    @Test
    public void allWrong() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = new CurrentGuessStatus[6];
        Arrays.fill(expected, ABSENT);
        assertArrayEquals(expected, wordEval.compareWords("CROUCH", "APPLES"));
    }

    @Test
    public void allMisplaced() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = new CurrentGuessStatus[6];
        Arrays.fill(expected, PRESENT);
        assertArrayEquals(expected, wordEval.compareWords("APPLES", "SELPPA"));
    }

    @Test
    public void inputLengthNotEqualAnswerLength() {
        WordEval wordEval = new WordEval();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> wordEval.compareWords("APPLE", "APPLES"));

            assertEquals("Guess' length differs from answer's length.", exception.getMessage());
    }

    @Test
    public void fiveLetterWord() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {ABSENT, CORRECT, CORRECT, ABSENT, PRESENT};
        assertArrayEquals(expected, wordEval.compareWords("train", "crane"));
    }

    @Test
    public void twoCallsOnTheSameObject() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {ABSENT, CORRECT, CORRECT, ABSENT, PRESENT};
        assertArrayEquals(expected, wordEval.compareWords("train", "crane"));
        CurrentGuessStatus[] expected2 = {ABSENT, PRESENT, ABSENT, PRESENT, ABSENT};
        assertArrayEquals(expected2, wordEval.compareWords("block", "chill"));
    }

    @Test
    public void greensResolvedBeforeYellows() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {ABSENT, CORRECT, CORRECT, CORRECT, CORRECT};
        assertArrayEquals(expected, wordEval.compareWords("EXXXE", "XXXXE"));
    }

    @Test
    public void caseNormalization() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = new CurrentGuessStatus[6];
        Arrays.fill(expected, CORRECT);
        assertArrayEquals(expected, wordEval.compareWords("apples", "APPLES"));

        CurrentGuessStatus[] expected2 = new CurrentGuessStatus[6];
        Arrays.fill(expected2, CORRECT);
        assertArrayEquals(expected2, wordEval.compareWords("APPLES", "apples"));
    }

    @Test
    public void yellowCompetition() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {ABSENT, ABSENT, PRESENT, ABSENT, PRESENT};
        assertArrayEquals(expected, wordEval.compareWords("SPEED", "ABIDE"));
    }

    @Test
    public void accentsNormalization() {
        WordEval wordEval = new WordEval();
        CurrentGuessStatus[] expected = {CORRECT, CORRECT, CORRECT, CORRECT, CORRECT};
        assertArrayEquals(expected, wordEval.compareWords("àpplë", "apple"));
    }
}