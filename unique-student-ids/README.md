# Unique Student IDs

A Java console program that generates an array of random, unique student index numbers (ranging from 1 to 40,000), sorts them in ascending order, and prints a greeting for each student.

## Features
* Dynamically creates an array of random size (between 20 and 100 elements).
* Generates random student IDs and verifies that there are no duplicates.
* Sorts the array in ascending order using a custom sorting method.
* Outputs a formatted greeting for every student (`Hello, s<ID>!`).

## Concepts Used
* Static methods and modular code structure
* 1D arrays (`int[]`)
* Random number generation (`java.util.concurrent.ThreadLocalRandom`)
* Duplicate detection using a frequency array
* Basic sorting algorithm (nested `for` loops)

## How to Run
1. Make sure you have the JDK (Java Development Kit) installed.
2. Compile the file in your terminal:
   ```bash
   javac UniqueStudentIds.java
   ```
3. Run the program:
   ```bash
   java UniqueStudentIds
   ```
