# Java Hangman

A console-based Hangman game written in Java. The goal is to guess a randomly selected English word before reaching the maximum number of mistakes.

## Features

- Random word selection from an English dictionary
- Over 9,000 words available after filtering
- Six mistakes allowed per round
- ASCII hangman visualization
- Tracking of previously used letters
- Case-insensitive letter input
- Input validation and error handling
- Multiple rounds without restarting the application
- Dictionary loading and filtering

## Technologies

- Java 25
- Java Collections Framework (ArrayList, HashSet, List, Set)
- Java NIO (Path, Files)
- Object-oriented programming
- Exception handling
- Git and GitHub

## How to Play

1. Start the game from the main menu.
2. Enter one English letter at a time.
3. Correct guesses reveal matching letters in the hidden word.
4. Incorrect guesses increase the mistake counter.
5. Guess the entire word before making six mistakes.

Repeated letters do not increase the mistake counter.

## Gameplay Example

```text
----- HANGMAN -----

1. Start game
2. Exit

Choose an option: 1

Game started. Good luck!

  +----+
  |    |
  O    |
  |    |
       |
       |
=========

Word: _pp_e
Mistakes: 2/6
Used letters: [p, e, z, x]

Enter a letter:
```

## Project Structure

```text
java-hangman/
├── src/
│   ├── Main.java
│   ├── GameRound.java
│   ├── WordProvider.java
│   ├── DrawHangman.java
│   └── GuessLetterResult.java
├── resources/
│   └── words.txt
├── .gitignore
└── README.md
```

| Class | Responsibility |
|---|---|
| Main | User input, menu and game flow |
| GameRound | Game state and guessing logic |
| WordProvider | Dictionary loading, filtering and random word selection |
| DrawHangman | ASCII hangman rendering |
| GuessLetterResult | Possible letter guessing results |

## Installation and Running

Requirements: JDK 25 and Git.

Clone the repository:

```bash
git clone https://github.com/arigfk/java-hangman.git
cd java-hangman
```

Compile the project:

```bash
javac -d out src/*.java
```

Run the game:

```bash
java -cp out Main
```

Run the application from the project root directory to ensure that the dictionary file can be found.

No external dependencies are required.

## Dictionary

The dictionary is based on the [Top 10,000 English Nouns](https://github.com/david47k/top-english-wordlists/blob/master/top_english_nouns_lower_10000.txt) word list compiled by [david47k](https://github.com/david47k) using Google Ngrams data.

The original compilation is licensed under [Creative Commons Attribution 3.0 Unported](https://creativecommons.org/licenses/by/3.0/).

The application filters the dictionary during loading, keeping only words with at least three letters containing lowercase English characters (a–z).

## Learning Objectives

- Practice Java Core
- Apply object-oriented programming principles
- Work with collections and files
- Understand exception handling and enums
- Improve code structure and encapsulation
- Practice Git version control