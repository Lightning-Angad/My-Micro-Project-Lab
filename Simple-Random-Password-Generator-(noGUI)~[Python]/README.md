# Random Password Generator

## About

A small command-line utility that creates a requested-length string using uppercase letters, lowercase letters, and digits.

## Core Features

- Prompts for the desired password length.
- Randomly selects each character from letters and digits.
- Prints the generated result.

## UI & UX Features

- Uses a single terminal prompt and result message.
- Has no graphical interface or configurable character sets.

## Tech Stack & Architecture

- **Language:** Python.
- **Libraries:** Python's built-in `random` module.
- **Flow:** Read desired length → select characters → print the generated string.
- The standard `random` module is not intended for cryptographic secrets; use a cryptographically secure generator for sensitive credentials.

## Repository Structure

```text
Simple-Random-Password-Generator-(noGUI)~[Python]/
├── README.md
└── PasswordGenerator-py.py
```

## Licenses and Credits

No project license file is provided, so reuse and redistribution terms are unspecified. The implementation is contained in this repository; no external content credits are documented.
