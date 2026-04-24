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
     - **Important Logic:** Performs a simple addition operation.

   - **`subtract(double a, double b)` Method:**
     - **Description:** Subtracts the second operand from the first.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
     - **Return Values:**  The difference between `a` and `b` (double).
     - **Important Logic:** Performs a simple subtraction operation.

   - **`multiply(double a, double b)` Method:**
     - **Description:** Multiplies two double-precision floating-point numbers.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
     - **Return Values:**  The product of `a` and `b` (double).
     - **Important Logic:** Performs a simple multiplication operation.

   - **`divide(double a, double b)` Method:**
     - **Description:** Divides the first operand by the second.
     - **Parameters:** 
        - `a`: The dividend (double).
        - `b`: The divisor (double).
     - **Return Values:**  The quotient of `a` divided by `b` (double).
     - **Important Logic:** Checks if the divisor (`b`) is zero. If it is, throws an `IllegalArgumentException` with the message "Nie mozna dzielic przez zero." (You cannot divide by zero.) Otherwise, performs the division operation.

   - **`power(double base, int exponent)` Method:**
     - **Description:** Raises the base to the given exponent.
     - **Parameters:** 
        - `base`: The base number (double).
        - `exponent`: The exponent (integer).
     - **Return Values:**  The result of raising `base` to the power of `exponent` (double).
     - **Important Logic:** Uses the `Math.pow()` method from the Java Math library to calculate the exponentiation.

   - **`factorial(int n)` Method:**
     - **Description:** Calculates the factorial of a non-negative integer.
     - **Parameters:** 
        - `n`: The integer for which to calculate the factorial (integer).
     - **Return Values:**  The factorial of `n` (long).
     - **Important Logic:** Throws an `IllegalArgumentException` if `n` is negative, with the message "Silnia jest zdefiniowana tylko dla n >= 0." (Factorial is defined only for n >= 0.). Otherwise, it iterates from 2 to `n`, multiplying the result by each number in the sequence.

   - **`gcd(int a, int b)` Method:**
     - **Description:** Calculates the greatest common divisor (GCD) of two integers using Euclid's algorithm.
     - **Parameters:** 
        - `a`: The first integer (integer).
        - `b`: The second integer (integer).
     - **Return Values:**  The GCD of `a` and `b` (integer).
     - **Important Logic:** Uses Euclid's algorithm to iteratively find the remainder until it reaches zero. The last non-zero remainder is the GCD.

   - **`lcm(int a, int b)` Method:**
     - **Description:** Calculates the least common multiple (LCM) of two integers.
     - **Parameters:** 
        - `a`: The first integer (integer).
        - `b`: The second integer (integer).
     - **Return Values:**  The LCM of `a` and `b` (integer).
     - **Important Logic:** If either `a` or `b` is zero, returns 0. Otherwise, calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

   - **`evaluateRpn(String expression)` Method:**
     - **Description:** Evaluates a mathematical expression in Reverse Polish Notation (RPN).
     - **Parameters:** 
        - `expression`: The RPN expression as a string.
     - **Return Values:**  The result of evaluating the RPN expression (double).
     - **Important Logic:**
       1. Checks if the input expression is null or empty, throwing an exception if it is.
       2. Splits the expression into tokens based on whitespace.
       3. Uses a stack to store operands and intermediate results.
       4. Iterates through each token:
          - If the token is a number, pushes it onto the stack.
          - If the token is an operator, pops two operands from the stack, applies the operator, and pushes the result back onto the stack.
       5. After processing all tokens, checks if there's exactly one value left on the stack (the final result). Throws an exception if not.
       6. Pops the final result from the stack and returns it.

   - **`isNumber(String token)` Method:**
     - **Description:** Checks if a given string represents a valid double-precision floating-point number.
     - **Parameters:** 
        - `token`: The string to check (string).
     - **Return Values:**  True if the string is a valid number, false otherwise (boolean).
     - **Important Logic:** Uses a try-catch block to attempt parsing the string as a double. If successful, returns true; otherwise, returns false.

   - **`applyOperator(double a, double b, String operator)` Method:**
     - **Description:** Applies an arithmetic operator to two operands.
     - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
        - `operator`: The operator symbol (string).
     - **Return Values:**  The result of applying the operator to `a` and `b` (double).
     - **Important Logic:** Uses a switch statement to determine the operator and call the corresponding method from the Calculator class. Throws an exception if an unknown operator is encountered.

**5. Pseudo Code:**



```
// Class: Calculator

// Method: add(double a, double b)
  1. Return (a + b)

// Method: subtract(double a, double b)
  1. Return (a - b)

// Method: multiply(double a, double b)
  1. Return (a * b)

// Method: divide(double a, double b)
  1. If (b == 0)
     - Throw an exception "Nie mozna dzielic przez zero."
  2. Return (a / b)

// Method: power(double base, int exponent)
  1. Return Math.pow(base, exponent)

// Method: factorial(int n)
  1. If (n < 0)
     - Throw an exception "Silnia jest zdefiniowana tylko dla n >= 0."
  2. Initialize result to 1
  3. For i from 2 to n
     - Multiply result by i
  4. Return result

// Method: gcd(int a, int b)
  1. Make both a and b absolute values
  2. While (b != 0)
     - Store b in temp
     - Set b to the remainder of a divided by b
     - Set a to temp
  3. Return a

// Method: lcm(int a, int b)
  1. If (a == 0 || b == 0)
     - Return 0
  2. Return (Math.abs(a * b)) / gcd(a, b)

// Method: evaluateRpn(String expression)
  1. If (expression is null or empty)
     - Throw an exception "Wyrazenie nie moze byc puste."
  2. Split the expression into tokens based on whitespace
  3. Create a stack to store operands and intermediate results
  4. For each token in the expression:
     - If token is a number
        - Push the parsed double value onto the stack
     - If token is an operator
        - Pop two operands from the stack
        - Apply the operator to the operands
        - Push the result back onto the stack
  5. If there's exactly one value left on the stack after processing all tokens:
     - Return the top of the stack (the final result)
  6. Otherwise, throw an exception "Niepoprawne wyrazenie RPN"



```

**Dependencies and Libraries:**

- **java.util.ArrayDeque:** This class is used for implementing a double-ended queue (deque), which is essential for the `evaluateRpn` method's functionality.
- **java.lang.Math:** This class provides mathematical functions like `pow()` used in the `power` method.



