package com.hssame19.termo.persistence;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class GameRepositoryTest {

    @Autowired GameRepository gameRepository;
    @Autowired EntityManager em;

    @Test
    void savesGameWithGuessesInOrder() {
        GameEntity game = new GameEntity("g1", "planet");
        game.addGuess("yellow");
        game.addGuess("active");
        game.addGuess("launch");
        gameRepository.save(game);

        em.flush();
        em.clear();

        GameEntity entity = gameRepository.findById("g1").orElseThrow();

        List<GuessEntity> guesses = entity.getGuesses();

        assertEquals(3, guesses.size());

        assertEquals("yellow", guesses.get(0).getGuess());
        assertEquals(1, guesses.get(0).getPosition());

        assertEquals("active", guesses.get(1).getGuess());
        assertEquals(2, guesses.get(1).getPosition());

        assertEquals("launch", guesses.get(2).getGuess());
        assertEquals(3, guesses.get(2).getPosition());
    }
}