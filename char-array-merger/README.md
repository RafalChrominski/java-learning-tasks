# Alternating Char Array Merger

A Java console program that merges two `char` arrays by alternating their elements into a single new array. The method also handles input arrays of different lengths by appending any remaining characters at the end.

## Features
* Combines two `char` arrays in an alternating pattern (e.g., `{'a', 'b', 'c'}` and `{'1', '2', '3'}` → `a1b2c3`).
* Safely handles arrays of unequal lengths without throwing an `ArrayIndexOutOfBoundsException`.
* Returns the newly created array from a dedicated static method.

## Concepts Used
* Static methods and return types (`char[]`)
* 1D character arrays
* Array indexing and boundary checking
* `for` loops and conditional logic

## How to Run
1. Make sure you have the JDK (Java Development Kit) installed.
2. Compile the file in your terminal:
   ```bash
   javac CharArrayMerger.java
   ```
3. Run the program:
   ```bash
   java CharArrayMerger
   ```
