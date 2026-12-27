package com.hssame19.termo.service;

import com.hssame19.termo.persistence.GameEntity;
import com.hssame19.termo.persistence.GameRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GameServiceTest {

    private final WordList wordList = new WordList();
    private final GameRepository gameRepository = mock(GameRepository.class);

    @Test
    public void guessNullInput() {
        GameService gameService = new GameService(wordList, gameRepository);
        NullInputException ex = assertThrows(
                NullInputException.class, () -> gameService.guess("any-id", null)
        );
        assertEquals("Guess cannot be empty.", ex.getMessage());
    }

    @Test
    public void unknownId() {
        GameService gameService = new GameService(wordList, gameRepository);

        when(gameRepository.findWithLockById("nonexistent")).thenReturn(Optional.empty());

        GameNotFoundException ex = assertThrows(
                GameNotFoundException.class, () -> gameService.guess("nonexistent", "spaces")
        );

        assertEquals("Game not found.", ex.getMessage());
    }

    @Test
    void revealsAnswerOnLoss() {
        GameEntity entity = new GameEntity("g1", "planet");
        entity.addGuess("absorb");
        entity.addGuess("absorb");
        entity.addGuess("absorb");
        entity.addGuess("absorb");
        entity.addGuess("absorb");
        when(gameRepository.findWithLockById("g1")).thenReturn(Optional.of(entity));

        GameService gameService = new GameService(wordList, gameRepository);
        GuessResult r = gameService.guess("g1", "babies");

        assertTrue(r.lost());
        assertEquals("planet", r.answer());
    }

    @Test
    void hidesAnswerWhileGameIsOn() {
        GameEntity entity = new GameEntity("g1", "planet");
        entity.addGuess("absorb");
        when(gameRepository.findWithLockById("g1")).thenReturn(Optional.of(entity));

        GameService gameService = new GameService(wordList, gameRepository);
        GuessResult r = gameService.guess("g1", "babies");

        assertFalse(r.lost());
        assertEquals(null, r.answer());
    }
}