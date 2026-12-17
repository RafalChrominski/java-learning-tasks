# Balanced Parentheses Checker

A Java console program that recursively checks whether a sequence of parentheses stored in a `char` array is properly balanced. Every opening parenthesis `(` must have a matching closing parenthesis `)` in the correct order.

## Example Output
```text
"(()())" -> true
"((()))" -> true
"()()()" -> true
"(()" -> false
"())(" -> false
")(" -> false
"" -> true
```

## Features
* Recursively tracks the balance of opening and closing parentheses.
* Terminates early if a closing parenthesis appears without a matching opening one (`balance < 0`).
* Correctly handles empty arrays (returns `true`).
* Includes a built-in suite of test cases in `main`.

## Concepts Used
* Recursion (base cases and recursive step)
* 1D and 2D character arrays (`char[]`, `char[][]`)
* Conditional logic and early returns

## How to Run
1. Make sure you have the JDK (Java Development Kit) installed.
2. Compile the file in your terminal:
   ```bash
   javac BalancedParentheses.java
   ```
3. Run the program:
   ```bash
   java BalancedParentheses
   ```
