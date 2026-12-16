# Termo (CLI Word Game)

A command-line Wordle/Termo clone built in Java. Players have 6 attempts to guess a randomly selected 6-letter word, receiving tile-by-tile feedback after each valid guess.

## How to Play

After each guess, the console prints feedback for each letter position:
* `[A]` (**Correct**): The letter is in the word and in the exact right spot.
* `[?]` (**Present**): The letter is in the word, but in a different spot.
* `[*]` (**Absent**): The letter is not in the word (or all instances of it have already been matched).

```text
.: Word Game (6 letters) :.

Your guess: spaces
[*] [*] [A] [*] [E] [*] 
(Attempts left: 5)

Your guess: apples
[A] [P] [P] [L] [E] [S] 
(Attempts left: 4)

Nice!
```

## Getting Started

### Prerequisites
* **Java 21+** (developed and tested on **Java 25**; uses pattern matching in `switch` expressions)
* **IntelliJ IDEA** (or any Java IDE with JUnit 5 support)

### Running the Game
1. Open the project folder in **IntelliJ IDEA**.
2. Navigate to `src/main/java/com/hssame19/termo/Main.java`.
3. Click the green **Run** button next to `public static void main` (or press `Shift + F10`).

### Running the Tests
The project includes a JUnit 5 test suite covering game state transitions, word validation, accent/case normalization, and duplicate-letter edge cases.

1. In IntelliJ IDEA, right-click the `src/test/java` directory.
2. Select **Run 'All Tests'** (or press `Ctrl + Shift + F10`).

## Project Structure

```text
src/
├── main/java/com/hssame19/termo/
│   ├── Main.java                      # Console I/O loop and display formatting
│   └── service/
│       ├── CurrentGuessStatus.java    # Enum: CORRECT, PRESENT, ABSENT
│       ├── Game.java                  # Attempt tracking, win/loss state, and rule enforcement
│       ├── TextNormalizer.java        # Case and diacritic/accent stripping utility
│       ├── WordEval.java              # Two-pass letter comparison algorithm
│       └── WordList.java              # Built-in 6-letter dictionary and random word picker
└── test/java/com/hssame19/termo/service/
    ├── GameTest.java
    ├── TextNormalizerTest.java
    ├── WordEvalTest.java
    └── WordListTest.java
```

## Design Decisions

* **Decoupled Game Engine & Console UI:** All game rules, state management, and evaluation logic live inside the `service` package (`Game`, `WordEval`, `WordList`), completely independent of `System.in` and `System.out`. `Main` acts strictly as a thin presentation layer, making the core logic straightforward to unit test or reuse with a GUI/web frontend later.
* **Exceptions Over `null` or Sentinel Values:** Rather than returning `null` or empty arrays on invalid actions, `Game.evalGuess()` enforces state invariants explicitly—throwing `IllegalArgumentException` when a guess isn't in the dictionary and `IllegalStateException` if a guess is attempted after the game has already been won or lost.
* **Two-Pass Evaluation Algorithm:** `WordEval.compareWords()` resolves guesses in two distinct passes against a frequency map of the answer's characters:
  1. **First pass (`CORRECT`):** Finds exact positional matches first and decrements their available counts in the frequency map.
  2. **Second pass (`PRESENT`):** Checks remaining non-matching letters against whatever character counts remain.
  
  *Why two passes?* A single left-to-right pass fails on duplicate letters. If the answer has one `'E'` at index 4 (`XXXXE`) and the player guesses `EXXXE`, a single pass would falsely mark index 0 as `PRESENT` before discovering the exact match at index 4—exhausting the `'E'` budget too early. Resolving greens before yellows prevents false positives.
* **Shared Text Normalization:** Both `WordList` (dictionary lookups) and `WordEval` (letter comparisons) route inputs through `TextNormalizer.normalize()`, which decomposes Unicode characters (`NFD`), strips diacritical marks (`\p{M}`), and lowercases via `Locale.ROOT`. Centralizing this guarantees that uppercase inputs or accented characters (e.g., `"ÀpplË"`) are handled identically across validation and scoring without locale-specific bugs.
