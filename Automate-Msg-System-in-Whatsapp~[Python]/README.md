# WhatsApp Message Automation

## About

A small project for sending one configured message to each contact in a list using a desktop browser workflow. The contact numbers and message are set directly in the script.

## Core Features

- Iterates over a configured list of phone numbers.
- Sends the configured message through `pywhatkit`.
- Uses a short delay and a simulated Enter key press during the send flow.
- Prints a success or failure message for each contact.

## UI & UX Features

- Uses terminal output to report progress and errors.
- Relies on the WhatsApp browser interface; it does not provide a separate graphical interface.
- The contact list in the source contains placeholder numbers. Use only with recipients' consent and in accordance with applicable service terms.

## Tech Stack & Architecture

- **Language:** Python
- **Dependencies:** `pywhatkit` and `pyautogui`; `time` is from the Python standard library.
- **Flow:** Configured contacts and message → send each message → report the result.

## Repository Structure

```text
Automate-Msg-System-in-Whatsapp~[Python]/
├── README.md
└── AutomateMsg-py.py
```

## Licenses and Credits

No project license file is provided, so reuse and redistribution terms are unspecified. This project uses `pywhatkit` and `pyautogui`; their respective authors retain the rights to those dependencies. WhatsApp is a trademark of its respective owner.
