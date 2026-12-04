# Guess the Number

## About

A command-line guessing game that selects a random integer within a range provided by the player and gives higher-or-lower hints until the correct number is entered.

## Core Features

- Lets the player choose the minimum and maximum bounds.
- Selects a random number from the chosen range, including the upper bound.
- Repeats guesses and indicates whether the target is higher or lower.
- Confirms when the correct number is guessed.

## UI & UX Features

- Uses terminal prompts and text feedback.
- Keeps the player in one guessing session until the answer is found.
- Does not include a graphical user interface.

## Tech Stack & Architecture

- **Language:** Java (JDK 17 or later for the random-number API used).
- **Libraries:** `java.util.Random` and `java.util.Scanner`.
- **Flow:** Read range → generate target → compare repeated guesses → report a correct guess.

## Repository Structure

```text
GuessTheNumber-Game-(noGUI)~[Java]/
├── README.md
└── NumberGuess.java
```

## Licenses and Credits

No project license file is provided, so reuse and redistribution terms are unspecified. The implementation is contained in this repository; no external content credits are documented.
