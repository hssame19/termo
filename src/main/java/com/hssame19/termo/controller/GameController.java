package com.hssame19.termo.controller;

import com.hssame19.termo.service.Game;
import com.hssame19.termo.service.GameService;
import com.hssame19.termo.service.GuessResult;
import org.springframework.web.bind.annotation.*;

@RestController
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/games")
    public CreateGameResponse createGame() {
        String gameId = gameService.createGame();
        Game game = gameService.getGame(gameId);
        return new CreateGameResponse(gameId, game.getAnswerLength(), game.getAttempts());
    }

    @PostMapping("/games/{gameId}/guesses")
    public GuessResponse guess(@PathVariable String gameId, @RequestBody GuessRequest request) {
        GuessResult r = gameService.guess(gameId, request.guess());
        return new GuessResponse(r.result(), r.attemptsLeft(), r.won(), r.lost(), r.answer());
    }
}