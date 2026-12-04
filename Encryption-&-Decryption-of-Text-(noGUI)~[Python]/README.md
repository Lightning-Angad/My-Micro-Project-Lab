# Text Encryption and Decryption

## About

An educational command-line exercise that applies reversible text transformations to a name or other short input. It demonstrates string reversal and character replacement; it is not suitable for protecting sensitive information.

## Core Features

- Offers encryption, decryption, and exit choices.
- Reverses short inputs.
- For longer inputs, replaces the first and last characters, reverses the text, and adds wrapper markers.
- Requests the original first and last characters as keys during decryption of longer inputs.

## UI & UX Features

- Uses terminal prompts and printed results.
- Keeps the interaction to one selected operation per run.
- Has no graphical interface.

## Tech Stack & Architecture

- **Language:** Python 3.10 or later (the script uses `match`/`case`).
- **Libraries:** Python built-in string operations and console input/output.
- **Flow:** Read text and operation → apply the corresponding transformation → print the result.

## Repository Structure

```text
Encryption-&-Decryption-of-Text-(noGUI)~[Python]/
├── README.md
└── EncrpytDecrpyt-py.py
```

## Licenses and Credits

No project license file is provided, so reuse and redistribution terms are unspecified. This is a repository-contained educational example; no external credits are documented. The transformation is not cryptographically secure.
