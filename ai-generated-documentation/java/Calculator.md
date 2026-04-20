![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Calculator.java Documentation

**1. Overview:**

This Java program implements a basic calculator with various arithmetic operations, including addition, subtraction, multiplication, division, exponentiation, factorial calculation, greatest common divisor (GCD), least common multiple (LCM), and Reverse Polish Notation (RPN) evaluation. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** Calculator.java

**4. Detailed Documentation:**

   - **`add(double a, double b)` Method:**
     - **Description:** Adds two double-precision floating-point numbers `a` and `b`.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
     - **Return Values:** Returns the sum of `a` and `b` as a double.
     - **Important Logic:**  None.

   - **`subtract(double a, double b)` Method:**
     - **Description:** Subtracts `b` from `a`.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
     - **Return Values:** Returns the difference between `a` and `b` as a double.
     - **Important Logic:** None.

   - **`multiply(double a, double b)` Method:**
     - **Description:** Multiplies two double-precision floating-point numbers `a` and `b`.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
     - **Return Values:** Returns the product of `a` and `b` as a double.
     - **Important Logic:** None.

   - **`divide(double a, double b)` Method:**
     - **Description:** Divides `a` by `b`.
     - **Parameters:** 
        - `a`: The dividend (double).
        - `b`: The divisor (double).
     - **Return Values:** Returns the quotient of `a` divided by `b` as a double.
     - **Important Logic:** Checks if `b` is zero. If it is, throws an `IllegalArgumentException` with the message "Nie mozna dzielic przez zero."

   - **`power(double base, int exponent)` Method:**
     - **Description:** Calculates `base` raised to the power of `exponent`.
     - **Parameters:** 
        - `base`: The base number (double).
        - `exponent`: The exponent (int).
     - **Return Values:** Returns the result of `base` raised to the power of `exponent` as a double.
     - **Important Logic:** Uses the `Math.pow()` method from the Java Math library.

   - **`factorial(int n)` Method:**
     - **Description:** Calculates the factorial of a non-negative integer `n`.
     - **Parameters:** 
        - `n`: The integer for which to calculate the factorial (int).
     - **Return Values:** Returns the factorial of `n` as a long.
     - **Important Logic:**
       - Checks if `n` is negative. If it is, throws an `IllegalArgumentException` with the message "Silnia jest zdefiniowana tylko dla n >= 0.".
       - Iterates from 2 to `n`, multiplying the result by each number in the loop.

   - **`gcd(int a, int b)` Method:**
     - **Description:** Calculates the greatest common divisor (GCD) of two integers `a` and `b`.
     - **Parameters:** 
        - `a`: The first integer (int).
        - `b`: The second integer (int).
     - **Return Values:** Returns the GCD of `a` and `b` as an int.
     - **Important Logic:** Uses Euclid's algorithm to efficiently find the GCD.

   - **`lcm(int a, int b)` Method:**
     - **Description:** Calculates the least common multiple (LCM) of two integers `a` and `b`.
     - **Parameters:** 
        - `a`: The first integer (int).
        - `b`: The second integer (int).
     - **Return Values:** Returns the LCM of `a` and `b` as an int.
     - **Important Logic:** Calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

   - **`evaluateRpn(String expression)` Method:**
     - **Description:** Evaluates a mathematical expression in Reverse Polish Notation (RPN).
     - **Parameters:** 
        - `expression`: The RPN expression as a string.
     - **Return Values:** Returns the result of evaluating the RPN expression as a double.
     - **Important Logic:**
       - Checks if the expression is null or empty, throwing an exception if it is.
       - Splits the expression into tokens based on whitespace.
       - Uses a stack to store operands and intermediate results.
       - Iterates through each token:
         - If the token is a number, push it onto the stack.
         - If the token is an operator, pop two operands from the stack, apply the operator, and push the result back onto the stack.
       - After processing all tokens, checks if there's exactly one value left on the stack (the final result). Throws an exception if not.
       - Pops the final result from the stack and returns it.

   - **`isNumber(String token)` Method:**
     - **Description:** Checks if a given string `token` represents a valid number.
     - **Parameters:** 
        - `token`: The string to check (String).
     - **Return Values:** Returns true if `token` is a valid number, false otherwise.
     - **Important Logic:** Attempts to parse the `token` as a double using `Double.parseDouble()`. If successful, it's a number; otherwise, it throws a `NumberFormatException`, indicating an invalid number.

   - **`applyOperator(double a, double b, String operator)` Method:**
     - **Description:** Applies the specified operator to operands `a` and `b`.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
        - `operator`: The operator symbol (String).
     - **Return Values:** Returns the result of applying the operator to `a` and `b` as a double.
     - **Important Logic:** Uses a switch statement to determine the operator and perform the corresponding calculation. Throws an `IllegalArgumentException` if an unknown operator is encountered.

   - **`main(String[] args)` Method:**
     - **Description:** The entry point of the program. Creates an instance of the `Calculator` class and demonstrates its functionality by calling various methods and printing the results.



**5. Pseudo Code:**


```
// Class: Calculator

// Method: add(double a, double b)
  1. Return a + b

// Method: subtract(double a, double b)
  1. Return a - b

// Method: multiply(double a, double b)
  1. Return a * b

// Method: divide(double a, double b)
  1. If b == 0 then
    - Throw an exception "Nie mozna dzielic przez zero."
  2. Return a / b

// Method: power(double base, int exponent)
  1. Return Math.pow(base, exponent)

// Method: factorial(int n)
  1. If n < 0 then
    - Throw an exception "Silnia jest zdefiniowana tylko dla n >= 0."
  2. Initialize result to 1
  3. For i from 2 to n do
    - Multiply result by i
  4. Return result

// Method: gcd(int a, int b)
  1. Make a and b absolute values
  2. While b != 0 do
    - Store b in temp
    - Set b to a % b
    - Set a to temp
  3. Return a

// Method: lcm(int a, int b)
  1. If a == 0 or b == 0 then
    - Return 0
  2. Return |a * b| / gcd(a, b)

// Method: evaluateRpn(String expression)
  1. If expression is null or empty then
    - Throw an exception "Wyrazenie nie moze byc puste."
  2. Split the expression into tokens based on whitespace
  3. Create a stack to store operands and intermediate results
  4. For each token in the expression do
    - If token is a number then
      - Push the parsed double value onto the stack
    - Else (token is an operator) then
      - Pop two operands from the stack
      - Apply the operator to the operands
      - Push the result back onto the stack
  5. If there's exactly one value left on the stack then
    - Return the top of the stack as the final result
  6. Otherwise, throw an exception "Niepoprawne wyrazenie RPN"

// Method: isNumber(String token)
  1. Try to parse token as a double
    - If successful, return true
    - If not, return false

// Method: applyOperator(double a, double b, String operator)
  1. Switch on the operator symbol
    - Case "+": Return a + b
    - Case "-": Return a - b
    - Case "*": Return a * b
    - Case "/": Return a / b
    - Default: Throw an exception "Nieznany operator"



**Dependencies and Libraries:**

- **java.util.ArrayDeque:** Used for implementing the stack data structure in the `evaluateRpn` method.
- **java.util.Deque:** Interface for the stack data structure.
- **java.lang.Math:** Provides mathematical functions like `pow()` used in the `power` method.



