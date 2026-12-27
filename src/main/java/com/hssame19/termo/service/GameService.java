package com.hssame19.termo.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.hssame19.termo.persistence.*;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GameService {

    private final WordList wordList;
    private final GameRepository gameRepository;

    public GameService(WordList wordList, GameRepository gameRepository) {
        this.wordList = wordList;
        this.gameRepository = gameRepository;
    }

    @Transactional
    public String createGame() {
        String answer = wordList.getWord();
        String gameId = UUID.randomUUID().toString();
        gameRepository.save(new GameEntity(gameId, answer));
        return gameId;
    }

    @Transactional(readOnly = true)
    public Game getGame(String gameId) {
        return rebuild(findEntity(gameId));
    }

    @Transactional
    public GuessResult guess(String gameId, String guess) {
        if (guess == null) throw new NullInputException("Guess cannot be empty.");

        GameEntity entity = findEntityWithLock(gameId);
        Game game = rebuild(entity);

        CurrentGuessStatus[] statuses = game.evalGuess(guess);

        entity.addGuess(guess);
        gameRepository.save(entity);

        String answer = game.isLost() ? entity.getAnswer() : null;

        return new GuessResult(List.of(statuses), game.getAttempts(), game.isWon(), game.isLost(), answer);
    }

    private GameEntity findEntity(String gameId) {
        return gameRepository.findById(gameId)
                .orElseThrow(() -> new GameNotFoundException("Game not found."));
    }

    private GameEntity findEntityWithLock(String gameId) {
        return gameRepository.findWithLockById(gameId)
                .orElseThrow(() -> new GameNotFoundException("Game not found."));
    }

    private Game rebuild(GameEntity entity) {
        Game game = new Game(entity.getAnswer(), wordList);
        for (GuessEntity old : entity.getGuesses()) {
            game.evalGuess(old.getGuess());
        }
        return game;
    }
}
