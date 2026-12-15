package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static com.hssame19.termo.service.CurrentGuessStatus.*;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private void guessNTimes(Game game, int n) {
        for(int i = n; i > 0; i--) {
            game.evalGuess("spaces");
        }
    }

    @Test
    public void startingState() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        assertEquals(6, game.getAttempts());
        assertFalse(game.isWon());
        assertFalse(game.isLost());
    }

    @Test
    public void guessingAnswer() {
        String answer = "apples";
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);

        CurrentGuessStatus[] currentExpected = new CurrentGuessStatus[6];
        Arrays.fill(currentExpected, CORRECT);

        assertArrayEquals(currentExpected, game.evalGuess(answer));
        assertEquals(5, game.getAttempts());
        assertTrue(game.isWon());
        assertFalse(game.isLost());

    }

    @Test
    public void winningOnLastAttempt() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        guessNTimes(game, 5);
        game.evalGuess("apples");

        assertEquals(0, game.getAttempts());
        assertTrue(game.isWon());
        assertFalse(game.isLost());
    }

    @Test
    public void oneWrongGuess() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        game.evalGuess("spaces");

        assertEquals(5, game.getAttempts());
        assertFalse(game.isWon());
        assertFalse(game.isLost());
    }

    @Test
    public void noAttemptsLeft() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        guessNTimes(game, 6);

        assertEquals(0, game.getAttempts());
        assertFalse(game.isWon());
        assertTrue(game.isLost());
    }

    @Test
    public void badInputLength() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        assertThrows(IllegalArgumentException.class, () -> game.evalGuess("electricity"));
        assertEquals(6, game.getAttempts());
    }

    @Test
    public void guessAfterWin() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        game.evalGuess("apples");

        assertThrows(IllegalStateException.class, () -> game.evalGuess("apples"));
    }

    @Test
    public void guessAfterLoss() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        guessNTimes(game, 6);

        assertThrows(IllegalStateException.class, () -> game.evalGuess("apples"));
    }

    @Test
    public void isNotWord() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        assertThrows(IllegalArgumentException.class, () -> game.evalGuess("zzzzzz"));
        assertEquals(6, game.getAttempts());
    }

    @Test
    public void validUpperCaseWord() {
        WordList wordList = new WordList();
        Game game = new Game("apples", wordList);
        game.evalGuess("SPACES");
        assertEquals(5, game.getAttempts());
    }
}