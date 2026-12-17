# Adjacent Duplicate Remover

A Java console program that recursively removes consecutive duplicate elements from an integer array and returns a new array containing the compacted sequence.

## Example Output
```text
Input:  [1, 1, 2, 2, 2, 3, 1, 1, 4, 4]
Output: 1 2 3 1 4
```

## Features
* Recursively traverses the array from start to end and builds the result from the back.
* Skips consecutive duplicate values while preserving non-adjacent duplicates.
* Safely handles empty arrays and single-element arrays.

## Concepts Used
* Recursion (base cases and recursive step)
* 1D integer arrays (`int[]`)
* Dynamic array creation and copying (`for` loop)

## How to Run
1. Make sure you have the JDK (Java Development Kit) installed.
2. Compile the file in your terminal:
   ```bash
   javac AdjacentDuplicateRemover.java
   ```
3. Run the program:
   ```bash
   java AdjacentDuplicateRemover
   ```
