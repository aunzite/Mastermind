# Mastermind Game

A colorful code-breaking game similar to Wordle, but with colors! Try to crack the secret color sequence within 10 attempts.

## 🎮 Game Overview

Think of it as "Wordle meets Colors" - instead of guessing letters, you're trying to figure out the right sequence of colors. After each guess, you'll get feedback:

- `O` - Right color, right spot! 🎯
- `-` - Right color, wrong spot 🔄 
- `X` - Color isn't in sequence ❌

## ⚙️ Features

```java
// Game modes
DIFFICULTY_MODES = ["Easy", "Hard"]  // Easy: No duplicates, Hard: Duplicates allowed
MAX_ATTEMPTS = 10
SCORE_START = 100
SCORE_PENALTY = -10

// Available colors
COLORS = {
    'R': "Red",
    'G': "Green", 
    'B': "Blue",
    'K': "Black",
    'W': "White",
    'P': "Pink",
    'Y': "Yellow",
    'V': "Violet"
}
```

## 🎯 How to Play

1. Start game: Enter username
2. Select mode:
   ```
   ||WELCOME TO MASTERMIND||
   1. Play
   2. How to
   3. Exit
   ```
3. Choose difficulty: `Easy/Hard`
4. Enter guesses using color codes (e.g., `RGBYW`)

## 👥 Authors

- Shakir V.
- Aun Ali

_Can you crack the code in less than 10 tries? 🎲_
