# Random Date Generator

A Java console application that generates a random, valid calendar date (day and month) for a user-specified year. The program accurately accounts for leap years and returns the result as a two-element integer array.

## Features
* Accepts any year as user input.
* Correctly determines whether the given year is a leap year (366 days) or a common year (365 days).
* Converts a randomly generated day of the year into an exact day and month, respecting varying month lengths (28, 29, 30, and 31 days).
* Returns the generated date as an `int[]` array (`[day, month]`).

## Concepts Used
* Static methods and array return types (`int[]`)
* Leap year calculation logic
* `while` loops and 1D arrays
* User input handling (`java.util.Scanner`)
* Random number generation (`java.util.concurrent.ThreadLocalRandom`)

## How to Run
1. Make sure you have the JDK (Java Development Kit) installed.
2. Compile the file in your terminal:
   ```bash
   javac RandomDateGenerator.java
   ```
3. Run the program:
   ```bash
   java RandomDateGenerator
   ```
