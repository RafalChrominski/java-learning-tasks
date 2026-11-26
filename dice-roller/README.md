# Dice Roller

A simple console application in Java that simulates rolling two six-sided dice. The program stores the roll history in a two-dimensional array and allows viewing it through a simple text interface.

## Features & Commands
The program responds to the following commands entered in the console:
* `r` or `roll` – performs a random roll of two dice (values from 1 to 6) and saves the result in the history.
* `s` or `show` – displays a list of all previous rolls.
* `e` or `exit` – exits the program.

## Concepts Used
* Java fundamentals
* User input handling (`java.util.Scanner`)
* Two-dimensional arrays (`int[][]`)
* `do-while` and `for` loops
* Pseudorandom number generation (`Math.random()`)

## How to Run
1. Make sure you have the JDK (Java Development Kit) installed.
2. Compile the file in your terminal:
   ```bash
   javac DiceRoller.java
   ```
3. Run the program:
   ```bash
   java DiceRoller
   ```
