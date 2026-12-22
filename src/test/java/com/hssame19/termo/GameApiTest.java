package com.hssame19.termo;

import com.hssame19.termo.service.GameService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
class GameApiTest {

    @Autowired
    private MockMvcTester mvc;
    @Autowired private GameService gameService;

    @Test
    void gameNotFound() {
        assertThat(mvc.post().uri("/games/nonexistent/guesses")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"guess\":\"spaces\"}"))
                .hasStatus(HttpStatus.NOT_FOUND
        );
    }

    @Test
    void notInDictionary() {
        String gameId = gameService.createGame();
        assertThat(mvc.post().uri("/games/" + gameId + "/guesses")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"guess\":\"zzzzzz\"}"))
                .hasStatus(HttpStatus.BAD_REQUEST
        );
    }

    @Test
    void emptyRequestBody() {
        String gameId = gameService.createGame();
        assertThat(mvc.post().uri("/games/" + gameId + "/guesses")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .hasStatus(HttpStatus.BAD_REQUEST
        );
    }

    @Test
    void dataConsistentAfterValidAttempt() {
        String gameId = gameService.createGame();

        assertThat(mvc.post().uri("/games/" + gameId + "/guesses")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"guess\":\"yellow\"}"))
                .hasStatus(HttpStatus.OK

        ).bodyJson().extractingPath("$.attemptsLeft").isEqualTo(5);
    }

    @Test
    void postReturnConsistent() {
        assertThat(mvc.post().uri("/games"))
                .bodyJson()
                .hasPathSatisfying("$.wordLength", path -> assertThat(path).isEqualTo(6))
                .hasPathSatisfying("$.attemptsLeft", path -> assertThat(path).isEqualTo(6)
                );
    }
}