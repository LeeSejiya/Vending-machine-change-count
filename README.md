# Snack Coin Payment Simulator

This lightweight Java console app simulates a vending machine payment system. Users input enum-based coin denominations (ONE, TWO, FIVE, TEN) via a Scanner. The program uses modern switch expressions to map coins to integer values, tracking the running total. Once the 15-unit price is met or exceeded, the loop ends and prints the exact change.

## Features
- **Enum-Based Logic:** Ensures type safety for coin denominations (`ONE`, `TWO`, `FIVE`, `TEN`).
- **Modern Java Syntax:** Uses Java 14+ switch expressions for clean, concise value mapping.
- **Interactive Console UI:** Provides real-time feedback on the running total and precise change calculation.
- **Error Handling:** Gracefully catches invalid inputs if an incorrect coin name is typed.

## Prerequisites
- **Java Development Kit (JDK) 14 or higher** is required (the project utilizes modern switch expressions introduced in Java 14).

## How to Run
1. Clone this repository or download the `SnackVendingMachine.java` file.
2. Open your terminal or command prompt and navigate to the folder containing the file.
3. Compile the Java file using the following command:
   ```bash
   javac SnackVendingMachine.java
   ```
4. Run the compiled program:
   ```bash
   java SnackVendingMachine
   ```

## Example Usage
