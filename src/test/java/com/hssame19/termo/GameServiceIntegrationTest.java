package com.hssame19.termo;

import com.hssame19.termo.service.GameService;
import com.hssame19.termo.service.GuessResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.util.*;
import java.util.concurrent.*;

@SpringBootTest
public class GameServiceIntegrationTest {

    @Autowired
    private GameService gameService;

    @Test
    void dataIsConsistent() {
        String gameId = gameService.createGame();
        GuessResult r = gameService.guess(gameId, "yellow");

        assertEquals(5, r.attemptsLeft());
        assertFalse(r.lost());
        assertEquals(r.attemptsLeft(), gameService.getGame(gameId).getAttempts());
    }

    @Test
    public void twoGuessesInARow() {
        String gameId = gameService.createGame();
        gameService.guess(gameId, "yellow");
        GuessResult second = gameService.guess(gameId, "absorb");

        assertEquals(4, second.attemptsLeft());
        assertEquals(4, gameService.getGame(gameId).getAttempts());
    }

    @Test
    void simultaneousGuessesAreSerialized() throws Exception {
        String gameId = gameService.createGame();
        int threads = 5;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch ready = new CountDownLatch(threads);
        CountDownLatch go = new CountDownLatch(1);
        List<Future<GuessResult>> futures = new ArrayList<>();

        try {
            for (int i = 0; i < threads; i++) {
                futures.add(pool.submit(() -> {
                    ready.countDown();                          // I'm at the gate
                    go.await();                                 // wait for the start signal
                    return gameService.guess(gameId, "yellow");
                }));
            }

            ready.await();                                      // all 5 are at the gate
            go.countDown();                                     // release them together

            Set<Integer> attemptsLeft = new HashSet<>();
            for (Future<GuessResult> f : futures) {
                attemptsLeft.add(f.get(10, TimeUnit.SECONDS).attemptsLeft());
            }

            assertEquals(Set.of(5, 4, 3, 2, 1), attemptsLeft);
        } finally {
            pool.shutdown();
        }
    }
}