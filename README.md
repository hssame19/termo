# Termo

A Wordle-style word game with a REST API, built with Java and Spring Boot.

You have 6 attempts to find a hidden 6-letter English word. After each guess, every letter is marked as correct, present, or absent. There is no daily limit: start a new game whenever you want.

> The original console version of the game is preserved at the [`cli-v1.0`](../../tree/cli-v1.0) tag.

## Features

- Unlimited play: every new game picks a random word from a built-in list of about 1,000 six-letter English words
- Guesses must be real words from the list, and invalid guesses don't cost an attempt
- Correct handling of repeated letters (see [How a guess is evaluated](#how-a-guess-is-evaluated))
- Case-insensitive guesses, with accents stripped before comparing
- Many games can be played at the same time, each identified by a random ID
- The answer never leaves the server

## Tech stack

- Java 17 or newer
- Spring Boot 4.2 (Spring Web)
- Maven (wrapper included)
- JUnit 5 and Spring's `MockMvcTester` for tests

## Running it

```
./mvnw spring-boot:run
```

On Windows PowerShell, use `.\mvnw.cmd spring-boot:run`. The server starts on `http://localhost:8080` (plain HTTP, not HTTPS).

To run the tests:

```
./mvnw test
```

## API

| Method | Path | Description |
|---|---|---|
| `POST` | `/games` | Start a new game |
| `POST` | `/games/{gameId}/guesses` | Submit a guess for a game |

### Start a game

```
curl -X POST http://localhost:8080/games
```

```json
{ "gameId": "3f2a8c1e-5b7d-4e0a-9c11-2d6f8a0b4e77", "wordLength": 6, "attemptsLeft": 6 }
```

### Make a guess

```
curl -X POST http://localhost:8080/games/3f2a8c1e-5b7d-4e0a-9c11-2d6f8a0b4e77/guesses \
  -H "Content-Type: application/json" \
  -d '{"guess": "spaces"}'
```

```json
{
  "result": ["ABSENT", "PRESENT", "CORRECT", "ABSENT", "CORRECT", "ABSENT"],
  "attemptsLeft": 5,
  "won": false,
  "lost": false
}
```

(On Windows, quoting JSON in a terminal is awkward. Use `curl.exe` with escaped quotes, or an `.http` file in IntelliJ.)

Each letter has one of three statuses:

- `CORRECT`: the right letter in the right position
- `PRESENT`: the letter is in the word, but in a different position
- `ABSENT`: the letter is not in the word (or all its occurrences are already accounted for)

### Errors

| Status | When | Message |
|---|---|---|
| `404 Not Found` | The game ID doesn't exist | `Game not found` |
| `400 Bad Request` | The guess is not in the word list (this includes wrong-length guesses) | `Not in word list.` |
| `400 Bad Request` | The body has no `guess` | `Guess cannot be empty.` |
| `409 Conflict` | The game is already won or lost | `Game is over.` |

Error responses currently contain the message as plain text.

## How a guess is evaluated

Repeated letters are the tricky part of Wordle. A guess is evaluated in two passes:

1. **Greens first.** Every position where the guess matches the answer is marked `CORRECT`, and that letter is used up from a count of the answer's letters.
2. **Yellows from what's left.** For the remaining positions, left to right, a letter is marked `PRESENT` only if there is still an unused copy of it in the answer.

A single pass would mark a letter yellow before a later green had a chance to claim it. For example, guessing a word with two `E`s against an answer with one `E` in the last position must leave the first `E` gray, because the green `E` uses it up. The unit tests cover this case and several others.

## Design decisions

- **Rules are separate from the interface.** `Game`, `WordEval`, `WordList`, and `TextNormalizer` know nothing about the console or HTTP. The same tested code ran the original CLI game and now runs behind the REST API.
- **Exceptions instead of `null` or status flags.** The game throws specific exceptions (`GameIsOverException`, `NotInWordListException`, `NullInputException`, `GameNotFoundException`), and a `@RestControllerAdvice` class maps each one to an HTTP status.
- **Validation happens before any state changes.** A rejected guess never costs an attempt.
- **Responses are explicit records.** The API returns small response records instead of the `Game` object, so the answer can never be serialized by accident.
- **One game per player.** `GameService` keeps games in a `ConcurrentHashMap` keyed by a random UUID, so IDs can't be guessed.
- **Consistent responses under concurrency.** A guess is evaluated and the resulting state (statuses, attempts left, won/lost) is read inside one `synchronized` block on that game, and returned as an immutable `GuessResult` snapshot. Two simultaneous requests for the same game can't mix their results.
- **One normalization rule.** Guesses and answers go through a shared `TextNormalizer` (lowercase, accents removed), so the word list and the evaluator always agree.

## Project structure

```
src/main/java/com/hssame19/termo/
    TermoApplication.java
    controller/     GameController, CustomExceptionsHandler,
                    CreateGameResponse, GuessRequest, GuessResponse
    service/        Game, GameService, GuessResult, WordEval, WordList,
                    TextNormalizer, CurrentGuessStatus, and the exceptions
src/test/java/com/hssame19/termo/
    GameApiTest.java        end-to-end API tests (MockMvcTester)
    service/                unit tests for the rules and the service
```

## Testing

- Unit tests for the evaluation algorithm (repeated letters, case, accents), the word list, the normalizer, the game rules, and the service
- API tests that send real requests through Spring MVC and check status codes and JSON, including the not-found, invalid-word, empty-body, and attempts-left cases

## Limitations and roadmap

- Games are stored in memory, so they are lost when the server restarts and never expire
- No front end yet: the game is played through the API
- Planned: PostgreSQL persistence, Docker, deployment, a simple web page, and separate lists for answers and accepted guesses
