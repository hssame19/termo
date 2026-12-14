package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static com.hssame19.termo.service.CurrentGuessStatus.*;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private void guessNTimes(Game game, int n) {
        for(int i = n; i > 0; i--) {
            game.evalGuess("spacer");
        }
    }

    @Test
    public void startingState() {
        Game game = new Game("apples");
        assertEquals(6, game.getAttempts());
        assertFalse(game.isWon());
        assertFalse(game.isLost());
    }

    @Test
    public void guessingAnswer() {
        String answer = "apples";
        Game game = new Game(answer);

        CurrentGuessStatus[] currentExpected = new CurrentGuessStatus[6];
        Arrays.fill(currentExpected, CORRECT);

        assertArrayEquals(currentExpected, game.evalGuess(answer));
        assertEquals(5, game.getAttempts());
        assertTrue(game.isWon());
        assertFalse(game.isLost());

    }

    @Test
    public void winningOnLastAttempt() {
        Game game = new Game("apples");
        guessNTimes(game, 5);
        game.evalGuess("apples");

        assertEquals(0, game.getAttempts());
        assertTrue(game.isWon());
        assertFalse(game.isLost());
    }

    @Test
    public void oneWrongGuess() {
        Game game = new Game("apples");
        game.evalGuess("spacer");

        assertEquals(5, game.getAttempts());
        assertFalse(game.isWon());
        assertFalse(game.isLost());
    }

    @Test
    public void noAttemptsLeft() {
        Game game = new Game("apples");
        guessNTimes(game, 6);

        assertEquals(0, game.getAttempts());
        assertFalse(game.isWon());
        assertTrue(game.isLost());
    }

    @Test
    public void badInputLength() {
        Game game = new Game("apples");
        assertThrows(IllegalArgumentException.class, () -> game.evalGuess("electricity"));
        assertEquals(6, game.getAttempts());
    }

    @Test
    public void guessAfterWin() {
        Game game = new Game("apples");
        game.evalGuess("apples");

        assertThrows(IllegalStateException.class, () -> game.evalGuess("apples"));
    }

    @Test
    public void guessAfterLoss() {
        Game game = new Game("apples");
        guessNTimes(game, 6);

        assertThrows(IllegalStateException.class, () -> game.evalGuess("apples"));
    }
}