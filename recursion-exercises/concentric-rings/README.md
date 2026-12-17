# Concentric Rings Matrix

A Java console program that uses recursion to fill a square 2D array (of size `2n x 2n`) with concentric rings of increasing integer values, starting from `1` on the outermost border.

## Example Output (for `n = 3`)
```text
1 1 1 1 1 1
1 2 2 2 2 1
1 2 3 3 2 1
1 2 3 3 2 1
1 2 2 2 2 1
1 1 1 1 1 1
```

## Features
* Accepts `n` from the user to dynamically determine the matrix size (`2n x 2n`).
* Recursively populates each concentric layer from the outside in.
* Prints the formatted 2D matrix to the console.

## Concepts Used
* Recursion (base case and recursive step)
* Two-dimensional arrays (`int[][]`)
* Nested `for` loops and boundary conditions
* User input handling (`java.util.Scanner`)

## How to Run
1. Make sure you have the JDK (Java Development Kit) installed.
2. Compile the file in your terminal:
   ```bash
   javac ConcentricRings.java
   ```
3. Run the program:
   ```bash
   java ConcentricRings
   ```
