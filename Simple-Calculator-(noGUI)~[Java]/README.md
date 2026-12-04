# Simple Calculator

## About

A compact command-line calculator that reads two decimal numbers and one operator, then prints the result.

## Core Features

- Supports addition, subtraction, multiplication, division, and remainder.
- Supports exponentiation and swapping the two input values.
- Prevents division by zero by reporting the result as undefined.
- Reports an invalid operator when the requested operation is unsupported.

## UI & UX Features

- Prompts for both numbers and an operator in the terminal.
- Formats numeric results to two decimal places.
- Performs one calculation per run; there is no graphical interface.

## Tech Stack & Architecture

- **Language:** Java.
- **Libraries:** `java.util.Scanner` for console input and `Math.pow` for exponentiation.
- **Flow:** Read two values and an operator → select the matching operation → print the result.

## Repository Structure

```text
Simple-Calculator-(noGUI)~[Java]/
├── README.md
└── SimpleCalculator.java
```

## Licenses and Credits

No project license file is provided, so reuse and redistribution terms are unspecified. The implementation is contained in this repository; no external content credits are documented.
