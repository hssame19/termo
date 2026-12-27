# Termo

A Wordle-style word game: guess the hidden six-letter English word in six attempts. Built as a Spring Boot REST API with a PostgreSQL database and a small browser front end, and packaged with Docker.

**Live demo:** https://termo-production.up.railway.app/

## Features

- Play in the browser: a 6x6 board with colored tiles (green = right letter in the right place, yellow = right letter in the wrong place, gray = not in the word).
- REST API to create games and submit guesses.
- Games are stored in PostgreSQL, so they survive restarts.
- The answer is never sent to the browser until the game is lost.
- Correct handling of repeated letters.
- Safe under concurrent requests on the same game.

## Tech stack

| Area | Tools |
|---|---|
| Language | Java 25 |
| Framework | Spring Boot 4 (Spring Web, Spring Data JPA / Hibernate) |
| Database | PostgreSQL, Flyway migrations |
| Front end | Plain HTML, CSS and JavaScript served by Spring Boot |
| Packaging | Docker (multi-stage build), Docker Compose for local development |
| Tests | JUnit 5, Mockito, MockMvc, `@DataJpaTest`, `@SpringBootTest` (H2 in tests) |

## Running locally

Requirements: JDK 25 and Docker Desktop (running).

```
./mvnw spring-boot:run
```

On Windows PowerShell use `.\mvnw.cmd spring-boot:run`. Spring Boot's Docker Compose support starts PostgreSQL from `compose.yaml` automatically and Flyway creates the tables. Then open http://localhost:8080.

### Tests

```
./mvnw test
```

Tests run against an in-memory H2 database, so Docker is not needed for them.

### Docker image

```
docker build -t termo .
docker run --rm -p 8080:8080 \
  -e SPRING_DOCKER_COMPOSE_ENABLED=false \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://<host>:5432/<database> \
  -e SPRING_DATASOURCE_USERNAME=<user> \
  -e SPRING_DATASOURCE_PASSWORD=<password> \
  termo
```

The app reads its port from the `PORT` environment variable (default 8080).

## API

### Create a game

`POST /games`

```json
{ "gameId": "47b03c53-1ad5-4548-acce-ba844241954c", "wordLength": 6, "attemptsLeft": 6 }
```

### Submit a guess

`POST /games/{gameId}/guesses`

Request:

```json
{ "guess": "yellow" }
```

Response:

```json
{
  "result": ["ABSENT", "PRESENT", "CORRECT", "ABSENT", "CORRECT", "ABSENT"],
  "attemptsLeft": 5,
  "won": false,
  "lost": false,
  "answer": null
}
```

`answer` is `null` unless the game was just lost.

### Errors

| Status | Message | When |
|---|---|---|
| 400 | `Not in word list.` | the guess is not a valid word |
| 400 | `Guess cannot be empty.` | the guess is missing |
| 404 | `Game not found.` | unknown game id |
| 409 | `Game is over.` | the game was already won or lost |

## How it works

- **Evaluation.** Each guess is scored in two passes: first the greens (consuming the letter counts), then the yellows from what is left. This handles duplicate letters correctly.
- **Facts, not state.** The database stores only the game's id, its answer and the ordered list of guesses. On each request the game is rebuilt by replaying the stored guesses through the same rules, so the attempts left are always derived and cannot get out of sync.
- **Concurrency.** Two simultaneous guesses on one game would race to insert the same position. The game row is locked (`PESSIMISTIC_WRITE`) while a guess is processed, so requests are served one at a time. A unique constraint on `(game_id, position)` is the safety net, and an integration test fires parallel guesses to check this.
- **Separation of concerns.** `Game` is a plain domain class with the rules and no database knowledge. `GameEntity` and `GuessEntity` map the tables. Only `GameService` talks to the repository, and the controller only translates HTTP.
- **Schema.** Flyway migrations define the tables, and Hibernate only validates that the entities match them.

## Project structure

```
src/main/java/com/hssame19/termo
  controller/    REST endpoints, request/response records, error handling
  service/       game rules, word list, evaluation, GameService
  persistence/   JPA entities and repository
src/main/resources
  db/migration/  Flyway SQL migrations
  static/        index.html, style.css, app.js
```

## Testing

- Unit tests for the rules, the word evaluation and the text normalization.
- API tests with MockMvc for status codes and response shape.
- A `@DataJpaTest` repository test for saving and reloading a game with its guesses in order.
- A service test with a mocked repository and a fixed answer (win, loss, answer hidden while playing).
- An integration test that sends concurrent guesses to the same game.

## Limitations and roadmap

- No user accounts: each page load starts a new game.
- English words only, from a fixed list of about a thousand six-letter words.
- Old games are never cleaned up.
- Tests use H2, not PostgreSQL. Running them against PostgreSQL with Testcontainers is a possible next step.
- Possible additions: user accounts with Spring Security, statistics, and a daily word.

## History

The first version was a console game in plain Java, kept in the [`cli-v1.0`](https://github.com/hssame19/termo/tree/cli-v1.0) tag.
