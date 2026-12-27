let data;
let currentRow = 0;
let currentCol = 0;
let gameOver = false;
let submitting = false;

function buildBoard(rows, cols) {
    const board = document.getElementById("board");
    board.style.gridTemplateColumns = `repeat(${cols}, 1fr)`;

    for (let r = 0; r < rows; r++) {
        for (let c = 0; c < cols; c++) {
            const tile = document.createElement("div");
            tile.className = "tile";
            tile.id = `tile-${r}-${c}`;
            board.appendChild(tile);
        }
    }
}

function buildKeyboard() {
    const keyboard = document.getElementById("keyboard");
    const layout = [
        ["q", "w", "e", "r", "t", "y", "u", "i", "o", "p"],
        ["a", "s", "d", "f", "g", "h", "j", "k", "l"],
        ["Enter", "z", "x", "c", "v", "b", "n", "m", "Backspace"]
    ];

    for (const row of layout) {
        const rowDiv = document.createElement("div");
        rowDiv.className = "keyboard-row";

        for (const key of row) {
            const button = document.createElement("button");
            button.className = "key";
            button.textContent = key === "Backspace" ? "Del" : key;
            button.addEventListener("click", () => {
                button.blur();
                handleKey(key);
            });
            rowDiv.appendChild(button);
        }

        keyboard.appendChild(rowDiv);
    }
}

function showMessage(text) {
    document.getElementById("message").textContent = text;
}

function readCurrentGuess() {
    let guess = "";
    for (let c = 0; c < data.wordLength; c++) {
        guess += document.getElementById(`tile-${currentRow}-${c}`).textContent;
    }
    return guess;
}

async function startGame() {
    const response = await fetch("/games", { method: "POST" });
    data = await response.json();

    document.getElementById("board").innerHTML = "";
    showMessage("");
    document.getElementById("new-game").hidden = true;
    currentRow = 0;
    currentCol = 0;
    gameOver = false;

    buildBoard(data.attemptsLeft, data.wordLength);
}

async function handleKey(key) {
    if (!data || gameOver) return;

    if (/^[a-zA-Z]$/.test(key)) {
        showMessage("");
        if (currentCol < data.wordLength) {
            document.getElementById(`tile-${currentRow}-${currentCol}`).textContent = key;
            currentCol++;
        }
    } else if (key === "Backspace") {
        if (currentCol > 0) {
            currentCol--;
            document.getElementById(`tile-${currentRow}-${currentCol}`).textContent = "";
        }
    } else if (key === "Enter" && currentCol === data.wordLength) {
        await submitGuess();
    }
}

async function submitGuess() {
    if (submitting) return;
    submitting = true;

    try {
        const guess = readCurrentGuess();

        const response = await fetch(`/games/${data.gameId}/guesses`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ guess })
        });

        if (!response.ok) {
            showMessage(await response.text());
            return;
        }

        const body = await response.json();
        for (let c = 0; c < data.wordLength; c++) {
            const tile = document.getElementById(`tile-${currentRow}-${c}`);
            tile.className = `tile ${body.result[c].toLowerCase()}`;
        }

        if (body.won) {
            showMessage("You won!");
            gameOver = true;
            document.getElementById("new-game").hidden = false;
        } else if (body.lost) {
            showMessage(`You lost. The word was ${body.answer}.`);
            gameOver = true;
            document.getElementById("new-game").hidden = false;
        }

        currentRow++;
        currentCol = 0;
    } finally {
        submitting = false;
    }
}

document.addEventListener("keydown", (event) => handleKey(event.key));
document.getElementById("new-game").addEventListener("click", startGame);

buildKeyboard();
startGame();