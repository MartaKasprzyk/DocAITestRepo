![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Calculator.java Documentation

**1. Overview:**

This Java code implements a simple calculator with various arithmetic operations, including addition, subtraction, multiplication, division, exponentiation, factorial calculation, greatest common divisor (GCD), least common multiple (LCM), and RPN (Reverse Polish Notation) expression evaluation. 

**2. Package/module name:**  None specified.

**3. Class/file name:** Calculator.java

**4. Detailed Documentation:**

* **`add(double a, double b)`:**
    - **Description:** Adds two double-precision floating-point numbers.
    - **Parameters:**
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:** 
        - Returns the sum of `a` and `b` as a double.
    - **Important Logic:**  None. It directly returns the sum of the two input values.

* **`subtract(double a, double b)`:**
    - **Description:** Subtracts the second operand from the first operand.
    - **Parameters:**
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:** 
        - Returns the difference between `a` and `b` as a double.
    - **Important Logic:** None. It directly returns the difference of the two input values.

* **`multiply(double a, double b)`:**
    - **Description:** Multiplies two double-precision floating-point numbers.
    - **Parameters:**
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:** 
        - Returns the product of `a` and `b` as a double.
    - **Important Logic:** None. It directly returns the product of the two input values.

* **`divide(double a, double b)`:**
    - **Description:** Divides the first operand by the second operand.
    - **Parameters:**
        - `a`: The dividend (double).
        - `b`: The divisor (double).
    - **Return Values:** 
        - Returns the quotient of `a` divided by `b` as a double.
    - **Important Logic:** Checks if the divisor (`b`) is zero. If it is, throws an `IllegalArgumentException` with the message "Nie mozna dzielic przez zero." (You cannot divide by zero). Otherwise, performs the division and returns the result.

* **`power(double base, int exponent)`:**
    - **Description:** Calculates the power of a double-precision floating-point number raised to an integer exponent.
    - **Parameters:**
        - `base`: The base number (double).
        - `exponent`: The exponent (integer).
    - **Return Values:** 
        - Returns the result of `base` raised to the power of `exponent` as a double.
    - **Important Logic:** Uses the `Math.pow()` method from the Java Math library to calculate the power.

* **`factorial(int n)`:**
    - **Description:** Calculates the factorial of a non-negative integer.
    - **Parameters:**
        - `n`: The integer for which to calculate the factorial (integer).
    - **Return Values:** 
        - Returns the factorial of `n` as a long integer.
    - **Important Logic:** Throws an `IllegalArgumentException` if `n` is negative, with the message "Silnia jest zdefiniowana tylko dla n >= 0." (The factorial is defined only for n >= 0). Otherwise, it iterates from 2 to `n`, multiplying the result by each number in the sequence.

* **`gcd(int a, int b)`:**
    - **Description:** Calculates the greatest common divisor (GCD) of two integers using Euclid's algorithm.
    - **Parameters:**
        - `a`: The first integer (integer).
        - `b`: The second integer (integer).
    - **Return Values:** 
        - Returns the GCD of `a` and `b` as an integer.
    - **Important Logic:** Uses Euclid's algorithm to iteratively find the remainder until it reaches zero. The last non-zero remainder is the GCD.

* **`lcm(int a, int b)`:**
    - **Description:** Calculates the least common multiple (LCM) of two integers.
    - **Parameters:**
        - `a`: The first integer (integer).
        - `b`: The second integer (integer).
    - **Return Values:** 
        - Returns the LCM of `a` and `b` as an integer.
    - **Important Logic:** If either `a` or `b` is zero, returns zero. Otherwise, calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

* **`evaluateRpn(String expression)`:**
    - **Description:** Evaluates a mathematical expression in Reverse Polish Notation (RPN).
    - **Parameters:**
        - `expression`: The RPN expression as a string.
    - **Return Values:** 
        - Returns the result of evaluating the RPN expression as a double.
    - **Important Logic:**
        1. Checks if the input expression is null or empty, throwing an exception if it is.
        2. Splits the expression into tokens based on whitespace.
        3. Uses a stack to store operands and intermediate results.
        4. Iterates through each token:
            - If the token is a number, pushes it onto the stack.
            - If the token is an operator, pops two operands from the stack, applies the operator, and pushes the result back onto the stack.
            - Throws an exception if there are not enough operands for an operator or if there are extra values on the stack after evaluation.
        5. Returns the final value on the stack, which represents the result of the RPN expression.

* **`isNumber(String token)`:**
    - **Description:** Checks if a given string can be parsed as a double-precision floating-point number.
    - **Parameters:**
        - `token`: The string to check (string).
    - **Return Values:** 
        - Returns true if the string represents a valid number, false otherwise.
    - **Important Logic:** Uses a try-catch block to attempt parsing the string as a double. If successful, returns true; otherwise, returns false.

* **`applyOperator(double a, double b, String operator)`:**
    - **Description:** Applies a specified arithmetic operator to two operands.
    - **Parameters:**
        - `a`: The first operand (double).
        - `b`: The second operand (double).
        - `operator`: The arithmetic operator as a string ("+", "-", "*", "/").
    - **Return Values:** 
        - Returns the result of applying the operator to `a` and `b` as a double.
    - **Important Logic:** Uses a switch statement to determine the operator and calls the corresponding method from the Calculator class (add, subtract, multiply, divide). Throws an exception if an unknown operator is encountered.



**5. Pseudo Code:**

```
// Class: Calculator

// Method: evaluateRpn(expression)
  1. Check if expression is null or empty.
    - If true, throw "Wyrazenie nie moze byc puste." exception.
  2. Split expression into tokens based on whitespace.
  3. Create a stack to store operands and intermediate results.
  4. Iterate through each token:
    - If token is a number:
      - Parse the token as a double.
      - Push the double onto the stack.
    - If token is an operator:
      - Pop two operands from the stack (b, a).
      - Apply the operator to a and b using applyOperator(a, b, token).
      - Push the result back onto the stack.
    - If token is not a number or operator:
      - Throw "Niepoprawne wyrazenie RPN" exception.
  5. Check if there is only one value left on the stack after processing all tokens.
    - If true, return the top of the stack as the result.
    - Otherwise, throw "Niepoprawne wyrazenie RPN" exception.



// Method: applyOperator(a, b, operator)
  1. Switch on the operator:
    - Case "+": Return a + b.
    - Case "-": Return a - b.
    - Case "*": Return a * b.
    - Case "/": 
      - Check if b is zero.
        - If true, throw "Nie mozna dzielic przez zero." exception.
        - Otherwise, return a / b.
    - Default: Throw "Nieznany operator" exception.



```

**6. Dependencies and Libraries:**

* **java.util.ArrayDeque:** Used for implementing the stack data structure in the `evaluateRpn` method.
* **java.util.Deque:** Interface for the stack data structure.
* **java.lang.Math:** Provides mathematical functions like `pow()` used in the `power` method.



