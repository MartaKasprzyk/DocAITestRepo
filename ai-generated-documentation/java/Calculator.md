![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Calculator.java Documentation

**1. Overview:**

This Java program implements a basic calculator with various arithmetic operations, including addition, subtraction, multiplication, division, exponentiation, factorial calculation, greatest common divisor (GCD), least common multiple (LCM), and Reverse Polish Notation (RPN) evaluation. 

**2. Package/module name:**  None (it's a standalone class)

**3. Class/file name:** Calculator.java

**4. Detailed Documentation:**

   - **`add(double a, double b)`:**
     - **Description:** Adds two double-precision floating-point numbers.
     - **Parameters:** 
         - `a`: The first operand (double).
         - `b`: The second operand (double).
     - **Return Values:**  The sum of `a` and `b` (double).
     - **Important Logic:** Performs a simple addition operation.

   - **`subtract(double a, double b)`:**
     - **Description:** Subtracts the second operand from the first.
     - **Parameters:** 
         - `a`: The first operand (double).
         - `b`: The second operand (double).
     - **Return Values:**  The difference between `a` and `b` (double).
     - **Important Logic:** Performs a simple subtraction operation.

   - **`multiply(double a, double b)`:**
     - **Description:** Multiplies two double-precision floating-point numbers.
     - **Parameters:** 
         - `a`: The first operand (double).
         - `b`: The second operand (double).
     - **Return Values:**  The product of `a` and `b` (double).
     - **Important Logic:** Performs a simple multiplication operation.

   - **`divide(double a, double b)`:**
     - **Description:** Divides the first operand by the second.
     - **Parameters:** 
         - `a`: The dividend (double).
         - `b`: The divisor (double).
     - **Return Values:**  The quotient of `a` divided by `b` (double).
     - **Important Logic:** Checks if the divisor (`b`) is zero. If it is, throws an `IllegalArgumentException` with the message "Nie mozna dzielic przez zero." Otherwise, performs the division operation.

   - **`power(double base, int exponent)`:**
     - **Description:** Calculates the result of raising a base to a given exponent.
     - **Parameters:** 
         - `base`: The base number (double).
         - `exponent`: The exponent (int).
     - **Return Values:**  The result of `base` raised to the power of `exponent` (double).
     - **Important Logic:** Uses the `Math.pow()` method from the Java Math library to calculate the power.

   - **`factorial(int n)`:**
     - **Description:** Calculates the factorial of a non-negative integer.
     - **Parameters:** 
         - `n`: The integer for which to calculate the factorial (int).
     - **Return Values:**  The factorial of `n` (long).
     - **Important Logic:** Throws an `IllegalArgumentException` if `n` is negative. Otherwise, iterates from 2 to `n`, multiplying the result by each number in the sequence.

   - **`gcd(int a, int b)`:**
     - **Description:** Calculates the greatest common divisor (GCD) of two integers using Euclid's algorithm.
     - **Parameters:** 
         - `a`: The first integer (int).
         - `b`: The second integer (int).
     - **Return Values:**  The GCD of `a` and `b` (int).
     - **Important Logic:** Uses Euclid's algorithm to iteratively find the remainder until it becomes zero. The last non-zero remainder is the GCD.

   - **`lcm(int a, int b)`:**
     - **Description:** Calculates the least common multiple (LCM) of two integers.
     - **Parameters:** 
         - `a`: The first integer (int).
         - `b`: The second integer (int).
     - **Return Values:**  The LCM of `a` and `b` (int).
     - **Important Logic:** Calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

   - **`evaluateRpn(String expression)`:**
     - **Description:** Evaluates a mathematical expression in Reverse Polish Notation (RPN).
     - **Parameters:** 
         - `expression`: The RPN expression as a string.
     - **Return Values:**  The result of evaluating the RPN expression (double).
     - **Important Logic:**
       1. Checks if the expression is null or empty. Throws an exception if it is.
       2. Splits the expression into tokens based on whitespace.
       3. Uses a stack to store operands and intermediate results.
       4. Iterates through each token:
          - If the token is a number, push it onto the stack.
          - If the token is an operator, pop two operands from the stack, apply the operator, and push the result back onto the stack.
       5. After processing all tokens, there should be only one value left on the stack, which is the final result. Throws an exception if there are any remaining values or if the stack is empty.

   - **`isNumber(String token)`:**
     - **Description:** Checks if a given string represents a valid number.
     - **Parameters:** 
         - `token`: The string to check (String).
     - **Return Values:**  True if the string is a valid number, false otherwise (boolean).
     - **Important Logic:** Attempts to parse the string as a double using `Double.parseDouble()`. If successful, it returns true; otherwise, it catches a `NumberFormatException` and returns false.

   - **`applyOperator(double a, double b, String operator)`:**
     - **Description:** Applies an arithmetic operator to two operands.
     - **Parameters:** 
         - `a`: The first operand (double).
         - `b`: The second operand (double).
         - `operator`: The arithmetic operator as a string ("+", "-", "*", "/").
     - **Return Values:**  The result of applying the operator to `a` and `b` (double).
     - **Important Logic:** Uses a switch statement to determine the operator and perform the corresponding calculation. Throws an exception if an unknown operator is encountered.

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
  1. While (b != 0)
     - Set temp = b
     - Set b = a % b
     - Set a = temp
  2. Return a

// Method: lcm(int a, int b)
  1. If (a == 0 || b == 0)
     - Return 0
  2. Return (Math.abs(a * b)) / gcd(a, b)

// Method: evaluateRpn(String expression)
  1. If (expression is null or empty)
     - Throw an exception "Wyrazenie nie moze byc puste."
  2. Split expression into tokens based on whitespace
  3. Initialize a stack
  4. For each token in the expression:
     - If token is a number
        - Push the parsed double value onto the stack
     - Else (token is an operator)
        - Pop two operands from the stack
        - Apply the operator to the operands
        - Push the result back onto the stack
  5. If there's only one element left on the stack, return it as the result
  6. Otherwise, throw an exception "Niepoprawne wyrazenie RPN"



```

**6. Dependencies and Libraries:**

* **java.util.ArrayDeque:** Used for implementing the stack data structure in the `evaluateRpn` method.
* **java.util.Deque:** Interface for the stack data structure.
* **java.lang.Math:** Provides mathematical functions like `pow()` used in the `power` method.



