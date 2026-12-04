# Simple Dice Throw Game

## About

A command-line dice game that rolls a chosen number of virtual six-sided dice, displays an ASCII die face for each roll, and reports the total.

## Core Features

- Accepts the quantity of dice to roll.
- Generates an independent value from one to six for each die.
- Displays an ASCII representation of each result.
- Adds the rolls and prints their total.
- Rejects a negative dice quantity.

## UI & UX Features

- Presents the dice faces directly in the terminal.
- Reports the total after all rolls.
- Does not include a graphical user interface.

## Tech Stack & Architecture

- **Language:** Java (JDK 17 or later for the text blocks and random-number API used).
- **Libraries:** `java.util.Random` and `java.util.Scanner`.
- **Flow:** Read quantity → roll and display each die → accumulate and print the total.

## Repository Structure

```text
Simple-Dice-Throw-Game-(noGUI)~[Java]/
├── README.md
└── diceRoll.java
```

## Licenses and Credits

No project license file is provided, so reuse and redistribution terms are unspecified. The implementation is contained in this repository; no external content credits are documented.
