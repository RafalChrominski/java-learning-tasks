# Tic-Tac-Toe

A classic console-based Tic-Tac-Toe game for two players written in Java. Players take turns placing their marks (`X` or `O`) on a 3x3 grid until one of them wins or the game ends in a draw.

## Features
* Randomly selects the starting player (`X` or `O`).
* Displays the numbered board at the start and updates the grid after every move.
* Validates user input (prevents choosing out-of-range or already occupied fields).
* Automatically detects winning combinations and draws.

## Concepts Used
* Java fundamentals
* 1D and 2D arrays (`char[]`, `int[][]`)
* `while` and `for` loops
* Conditional statements and input validation
* User input handling (`java.util.Scanner`)
* Pseudorandom number generation (`Math.random()`)

## How to Run
1. Make sure you have the JDK (Java Development Kit) installed.
2. Compile the file in your terminal:
   ```bash
   javac TicTacToe.java
   ```
3. Run the program:
   ```bash
   java TicTacToe
   ```
