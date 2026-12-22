package com.hssame19.termo.service;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GameService {

    private final WordList wordList;
    private final Map<String, Game> games = new ConcurrentHashMap<>();

    public GameService(WordList wordList) {
        this.wordList = wordList;
    }

    public String createGame() {
        String answer = wordList.getWord();
        Game game = new Game(answer, wordList);
        String gameId = UUID.randomUUID().toString();
        games.put(gameId, game);
        return gameId;
    }

    public Game getGame(String gameId) {
        if(games.containsKey(gameId)) {
            return games.get(gameId);
        } else {
            throw new GameNotFoundException("Game not found.");
        }
    }

    public GuessResult guess(String gameId, String guess) {

        if(guess == null) {
            throw new NullInputException("Guess cannot be empty.");
        }

        Game game = getGame(gameId);

        synchronized (game) {
            CurrentGuessStatus[] statuses = game.evalGuess(guess);
            return new GuessResult(
                List.of(statuses),
                game.getAttempts(),
                game.isWon(),
                game.isLost()
            );
        }
    }
}
