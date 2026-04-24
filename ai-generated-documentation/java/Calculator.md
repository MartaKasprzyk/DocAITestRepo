![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Calculator.java Documentation

**1. Overview:**

This Java code defines a `Calculator` class that provides various mathematical operations, including basic arithmetic (+, -, *, /), exponentiation (power), factorial calculation, greatest common divisor (GCD) and least common multiple (LCM) calculations, and evaluation of Reverse Polish Notation (RPN) expressions. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** Calculator.java

**4. Detailed Documentation:**

   - **`add(double a, double b)`:**
     - **Description:** Adds two double-precision floating-point numbers.
     - **Parameters:** 
         - `a`: The first operand (double).
         - `b`: The second operand (double).
     - **Return Values:** Returns the sum of `a` and `b` as a double.
     - **Important Logic:**  None, it simply performs addition.

   - **`subtract(double a, double b)`:**
     - **Description:** Subtracts two double-precision floating-point numbers.
     - **Parameters:** 
         - `a`: The first operand (double).
         - `b`: The second operand (double).
     - **Return Values:** Returns the difference between `a` and `b` as a double.
     - **Important Logic:** None, it simply performs subtraction.

   - **`multiply(double a, double b)`:**
     - **Description:** Multiplies two double-precision floating-point numbers.
     - **Parameters:** 
         - `a`: The first operand (double).
         - `b`: The second operand (double).
     - **Return Values:** Returns the product of `a` and `b` as a double.
     - **Important Logic:** None, it simply performs multiplication.

   - **`divide(double a, double b)`:**
     - **Description:** Divides two double-precision floating-point numbers.
     - **Parameters:** 
         - `a`: The dividend (double).
         - `b`: The divisor (double).
     - **Return Values:** Returns the quotient of `a` divided by `b` as a double.
     - **Important Logic:** Checks if the divisor (`b`) is zero. If it is, throws an `IllegalArgumentException` with the message "Nie mozna dzielic przez zero." (You cannot divide by zero). Otherwise, performs division.

   - **`power(double base, int exponent)`:**
     - **Description:** Calculates the result of raising a double-precision floating-point number to a given integer power.
     - **Parameters:** 
         - `base`: The base number (double).
         - `exponent`: The power to which the base is raised (int).
     - **Return Values:** Returns the result of `base` raised to the power of `exponent` as a double.
     - **Important Logic:** Uses the `Math.pow()` method from the Java Math library to perform the exponentiation.

   - **`factorial(int n)`:**
     - **Description:** Calculates the factorial of a non-negative integer.
     - **Parameters:** 
         - `n`: The integer for which to calculate the factorial (int).
     - **Return Values:** Returns the factorial of `n` as a long.
     - **Important Logic:** Throws an `IllegalArgumentException` if `n` is negative, with the message "Silnia jest zdefiniowana tylko dla n >= 0." (The factorial is defined only for n >= 0). Otherwise, iterates from 2 to `n`, multiplying the result by each number in the sequence.

   - **`gcd(int a, int b)`:**
     - **Description:** Calculates the greatest common divisor (GCD) of two integers using Euclid's algorithm.
     - **Parameters:** 
         - `a`: The first integer (int).
         - `b`: The second integer (int).
     - **Return Values:** Returns the GCD of `a` and `b` as an int.
     - **Important Logic:** Uses Euclid's algorithm to iteratively find the remainder until it becomes zero. The last non-zero remainder is the GCD.

   - **`lcm(int a, int b)`:**
     - **Description:** Calculates the least common multiple (LCM) of two integers.
     - **Parameters:** 
         - `a`: The first integer (int).
         - `b`: The second integer (int).
     - **Return Values:** Returns the LCM of `a` and `b` as an int.
     - **Important Logic:** If either `a` or `b` is zero, returns 0. Otherwise, calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

   - **`evaluateRpn(String expression)`:**
     - **Description:** Evaluates a mathematical expression in Reverse Polish Notation (RPN).
     - **Parameters:** 
         - `expression`: The RPN expression as a string.
     - **Return Values:** Returns the result of evaluating the RPN expression as a double.
     - **Important Logic:**
         1. Checks if the expression is null or empty, throwing an exception if it is.
         2. Splits the expression into tokens based on whitespace.
         3. Uses a stack to store operands and intermediate results.
         4. Iterates through each token:
            - If the token is a number, pushes it onto the stack.
            - If the token is an operator, pops two operands from the stack, applies the operator, and pushes the result back onto the stack.
         5. After processing all tokens, checks if there's exactly one value left on the stack (the final result). Throws an exception if not.
         6. Pops the final result from the stack and returns it.

   - **`isNumber(String token)`:**
     - **Description:** Checks if a given string represents a valid double-precision floating-point number.
     - **Parameters:** 
         - `token`: The string to check (String).
     - **Return Values:** Returns true if the string is a valid number, false otherwise.
     - **Important Logic:** Uses a try-catch block to attempt parsing the string as a double. If successful, returns true; otherwise, returns false.

   - **`applyOperator(double a, double b, String operator)`:**
     - **Description:** Applies a given mathematical operator to two operands.
     - **Parameters:** 
         - `a`: The first operand (double).
         - `b`: The second operand (double).
         - `operator`: The operator to apply (String).
     - **Return Values:** Returns the result of applying the operator to `a` and `b` as a double.
     - **Important Logic:** Uses a switch statement to determine the operator and call the corresponding function from the `Calculator` class. Throws an exception if an unknown operator is encountered.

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
  3. Return a

// Method: lcm(int a, int b)
  1. If a == 0 or b == 0 then
     2. Return 0
  3. Return |a * b| / gcd(a, b)

// Method: evaluateRpn(String expression)
  1. If expression is null or empty then
     2. Throw an exception "Wyrazenie nie moze byc puste."
  2. Split expression into tokens based on whitespace
  3. Create a stack of doubles
  4. For each token in the expression do
     5. If token is a number then
        6. Push the parsed double onto the stack
     7. Else (token is an operator) then
        8. Pop two operands from the stack
        9. Apply the operator to the operands
       10. Push the result back onto the stack
  5. If there's exactly one value left on the stack then
     6. Return the top of the stack
  7. Otherwise, throw an exception "Niepoprawne wyrazenie RPN"

// Method: isNumber(String token)
  1. Try to parse token as a double
     2. If successful, return true
     3. Otherwise, return false

// Method: applyOperator(double a, double b, String operator)
  1. Switch on the operator
     2. Case "+": Return add(a, b)
     3. Case "-": Return subtract(a, b)
     4. Case "*": Return multiply(a, b)
     5. Case "/": Return divide(a, b)
     6. Default: Throw an exception "Nieznany operator"



```

**Dependencies and Libraries:**

- **java.util.ArrayDeque:** Used for implementing the stack data structure in the `evaluateRpn` method.
- **java.util.Deque:** Interface for the stack data structure.
- **java.lang.Math:** Provides mathematical functions like `pow()` used in the `power` method.



