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
     - **Description:** Adds two double-precision floating-point numbers.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
     - **Return Values:**  The sum of `a` and `b` (double).
     - **Important Logic:** None.

   - **`subtract(double a, double b)` Method:**
     - **Description:** Subtracts the second operand from the first.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
     - **Return Values:**  The difference between `a` and `b` (double).
     - **Important Logic:** None.

   - **`multiply(double a, double b)` Method:**
     - **Description:** Multiplies two double-precision floating-point numbers.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
     - **Return Values:**  The product of `a` and `b` (double).
     - **Important Logic:** None.

   - **`divide(double a, double b)` Method:**
     - **Description:** Divides the first operand by the second.
     - **Parameters:** 
        - `a`: The dividend (double).
        - `b`: The divisor (double).
     - **Return Values:**  The quotient of `a` divided by `b` (double).
     - **Important Logic:**
       - Checks if the divisor (`b`) is zero. If it is, throws an `IllegalArgumentException` with the message "Nie mozna dzielic przez zero."

   - **`power(double base, int exponent)` Method:**
     - **Description:** Calculates the result of raising the base to the given exponent.
     - **Parameters:** 
        - `base`: The base number (double).
        - `exponent`: The exponent (int).
     - **Return Values:**  The result of `base` raised to the power of `exponent` (double).
     - **Important Logic:** Uses the `Math.pow()` method from the Java Math library.

   - **`factorial(int n)` Method:**
     - **Description:** Calculates the factorial of a non-negative integer.
     - **Parameters:** 
        - `n`: The integer for which to calculate the factorial (int).
     - **Return Values:**  The factorial of `n` (long).
     - **Important Logic:**
       - Checks if `n` is negative. If it is, throws an `IllegalArgumentException` with the message "Silnia jest zdefiniowana tylko dla n >= 0.".
       - Iterates from 2 to `n`, multiplying the result by each number in the range.

   - **`gcd(int a, int b)` Method:**
     - **Description:** Calculates the greatest common divisor (GCD) of two integers using Euclid's algorithm.
     - **Parameters:** 
        - `a`: The first integer (int).
        - `b`: The second integer (int).
     - **Return Values:**  The GCD of `a` and `b` (int).
     - **Important Logic:**
       - Uses Euclid's algorithm to iteratively find the remainder until it becomes zero. The last non-zero remainder is the GCD.

   - **`lcm(int a, int b)` Method:**
     - **Description:** Calculates the least common multiple (LCM) of two integers.
     - **Parameters:** 
        - `a`: The first integer (int).
        - `b`: The second integer (int).
     - **Return Values:**  The LCM of `a` and `b` (int).
     - **Important Logic:**
       - If either `a` or `b` is zero, returns 0.
       - Otherwise, calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

   - **`evaluateRpn(String expression)` Method:**
     - **Description:** Evaluates a mathematical expression in Reverse Polish Notation (RPN).
     - **Parameters:** 
        - `expression`: The RPN expression as a string.
     - **Return Values:**  The result of evaluating the RPN expression (double).
     - **Important Logic:**
       - Checks if the expression is null or empty, throwing an exception if it is.
       - Splits the expression into tokens based on whitespace.
       - Uses a stack to store operands and intermediate results.
       - Iterates through each token:
         - If the token is a number, pushes it onto the stack.
         - If the token is an operator, pops two operands from the stack, applies the operator, and pushes the result back onto the stack.
       - After processing all tokens, checks if there's exactly one value left on the stack (the final result). Throws an exception if not.
       - Pops the final result from the stack and returns it.

   - **`isNumber(String token)` Method:**
     - **Description:** Checks if a given string represents a valid double-precision floating-point number.
     - **Parameters:** 
        - `token`: The string to check (String).
     - **Return Values:**  True if the string is a valid number, false otherwise (boolean).
     - **Important Logic:** Uses a try-catch block to attempt parsing the string as a double. If successful, returns true; otherwise, returns false.

   - **`applyOperator(double a, double b, String operator)` Method:**
     - **Description:** Applies a specified arithmetic operator to two operands.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
        - `operator`: The arithmetic operator as a string ("+", "-", "*", "/").
     - **Return Values:**  The result of applying the operator to `a` and `b` (double).
     - **Important Logic:** Uses a switch statement to determine the operator and call the corresponding method from the Calculator class. Throws an exception if an unknown operator is encountered.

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
    2. Throw an exception "Nie mozna dzielic przez zero."
  3. Return a / b

// Method: power(double base, int exponent)
  1. Return Math.pow(base, exponent)

// Method: factorial(int n)
  1. If n < 0 then
    2. Throw an exception "Silnia jest zdefiniowana tylko dla n >= 0."
  3. Initialize result to 1
  4. For i from 2 to n do
    5. Multiply result by i
  6. Return result

// Method: gcd(int a, int b)
  1. Make a and b absolute values
  2. While b != 0 do
    3. Store b in temp
    4. Set b to the remainder of a divided by b
    5. Set a to temp
  6. Return a

// Method: lcm(int a, int b)
  1. If a == 0 or b == 0 then
    2. Return 0
  3. Return (a * b) / gcd(a, b)

// Method: evaluateRpn(String expression)
  1. If expression is null or empty then
    2. Throw an exception "Wyrazenie nie moze byc puste."
  3. Split the expression into tokens based on whitespace
  4. Create a stack to store operands and intermediate results
  5. For each token in the expression do
    6. If token is a number then
      7. Push the parsed double value onto the stack
    8. Else if token is an operator then
      9. Pop two operands from the stack
     10. Apply the operator to the operands using applyOperator()
     11. Push the result back onto the stack
  12. If there's exactly one value left on the stack then
    13. Return the top of the stack
  14. Otherwise, throw an exception "Niepoprawne wyrazenie RPN"

// Method: isNumber(String token)
  1. Try to parse token as a double
  2. If successful, return true
  3. Otherwise, return false

// Method: applyOperator(double a, double b, String operator)
  1. Switch on the operator
    2. Case "+": Return a + b
    3. Case "-": Return a - b
    4. Case "*": Return a * b
    5. Case "/": Return a / b
    6. Default: Throw an exception "Nieznany operator"



```

**Dependencies and Libraries:**

- **java.util.ArrayDeque:** This class provides a double-ended queue implementation, used in the `evaluateRpn` method for storing operands and intermediate results. Equivalent libraries in other languages include:
    - Python: `collections.deque`
    - JavaScript: `Array` (can be used as a deque with appropriate methods)

- **java.lang.Math:** This class provides mathematical functions, including `pow()` used in the `power` method. Equivalent libraries in other languages include:
    - Python: `math` module
    - JavaScript: `Math` object



