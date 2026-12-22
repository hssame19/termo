package com.hssame19.termo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameServiceTest {

    private final WordList wordList = new WordList();

    @Test
    public void guessNullInput() {
        GameService gameService = new GameService(wordList);
        String gameId = gameService.createGame();
        NullInputException ex = assertThrows(
                NullInputException.class, () -> gameService.guess(gameId, null)
        );
        assertEquals("Guess cannot be empty.", ex.getMessage());
    }

    @Test
    public void unknownId() {
        GameService gameService = new GameService(wordList);
        GameNotFoundException ex = assertThrows(
                GameNotFoundException.class, () -> gameService.guess("nonexistent", "spaces")
        );
        assertEquals("Game not found.", ex.getMessage());
    }

    @Test
    public void dataIsConsistent() {
        GameService gameService = new GameService(wordList);
        String gameId = gameService.createGame();

        GuessResult r = gameService.guess(gameId, "yellow");

        assertEquals(5, r.attemptsLeft());
        assertFalse(r.lost());
        assertEquals(r.attemptsLeft(), gameService.getGame(gameId).getAttempts());
    }
}