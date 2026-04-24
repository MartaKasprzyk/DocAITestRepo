![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Calculator Documentation

**1. Overview:**

This Java code defines a `Calculator` class that provides various mathematical operations, including basic arithmetic (+, -, *, /), exponentiation (power), factorial calculation, greatest common divisor (GCD) and least common multiple (LCM) calculations, and evaluation of Reverse Polish Notation (RPN) expressions. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** `Calculator.java`

**4. Detailed Documentation:**

* **`add(double a, double b)`:**
    - **Description:** Adds two double-precision floating-point numbers.
    - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:**  The sum of `a` and `b` (double).
    - **Important Logic:** Performs a simple addition operation.

* **`subtract(double a, double b)`:**
    - **Description:** Subtracts the second operand from the first.
    - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:**  The difference between `a` and `b` (double).
    - **Important Logic:** Performs a simple subtraction operation.

* **`multiply(double a, double b)`:**
    - **Description:** Multiplies two double-precision floating-point numbers.
    - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:**  The product of `a` and `b` (double).
    - **Important Logic:** Performs a simple multiplication operation.

* **`divide(double a, double b)`:**
    - **Description:** Divides the first operand by the second.
    - **Parameters:** 
        - `a`: The dividend (double).
        - `b`: The divisor (double).
    - **Return Values:**  The quotient of `a` divided by `b` (double).
    - **Important Logic:** Checks if the divisor (`b`) is zero. If it is, throws an `IllegalArgumentException` with a message "Nie mozna dzielic przez zero." (You cannot divide by zero.) Otherwise, performs the division operation.

* **`power(double base, int exponent)`:**
    - **Description:** Calculates the result of raising the base to the given exponent.
    - **Parameters:** 
        - `base`: The base number (double).
        - `exponent`: The exponent (integer).
    - **Return Values:**  The result of `base` raised to the power of `exponent` (double).
    - **Important Logic:** Uses the `Math.pow()` method from the Java Math library to calculate the exponentiation.

* **`factorial(int n)`:**
    - **Description:** Calculates the factorial of a non-negative integer.
    - **Parameters:** 
        - `n`: The integer for which to calculate the factorial (integer).
    - **Return Values:**  The factorial of `n` (long).
    - **Important Logic:** Throws an `IllegalArgumentException` if `n` is negative, as factorials are only defined for non-negative integers. Otherwise, it iterates from 2 to `n`, multiplying the result by each number in the sequence.

* **`gcd(int a, int b)`:**
    - **Description:** Calculates the greatest common divisor (GCD) of two integers using Euclid's algorithm.
    - **Parameters:** 
        - `a`: The first integer (integer).
        - `b`: The second integer (integer).
    - **Return Values:**  The GCD of `a` and `b` (integer).
    - **Important Logic:** Uses Euclid's algorithm to iteratively find the remainder until it reaches zero. The last non-zero remainder is the GCD.

* **`lcm(int a, int b)`:**
    - **Description:** Calculates the least common multiple (LCM) of two integers.
    - **Parameters:** 
        - `a`: The first integer (integer).
        - `b`: The second integer (integer).
    - **Return Values:**  The LCM of `a` and `b` (integer).
    - **Important Logic:** Calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

* **`evaluateRpn(String expression)`:**
    - **Description:** Evaluates a Reverse Polish Notation (RPN) expression.
    - **Parameters:** 
        - `expression`: The RPN expression as a string.
    - **Return Values:**  The result of evaluating the RPN expression (double).
    - **Important Logic:**
        1. Checks if the expression is null or empty, throwing an exception if it is.
        2. Splits the expression into tokens based on whitespace.
        3. Uses a `Deque` to store operands and intermediate results.
        4. Iterates through each token:
            - If the token is a number, pushes it onto the stack.
            - If the token is an operator, pops two operands from the stack, applies the operator, and pushes the result back onto the stack.
            - Throws an exception if there are not enough operands for an operator or if there are extra values on the stack after evaluation.
        5. Returns the single value remaining on the stack after evaluation.

* **`isNumber(String token)`:**
    - **Description:** Checks if a given string represents a valid double-precision floating-point number.
    - **Parameters:** 
        - `token`: The string to check (string).
    - **Return Values:**  True if the string is a valid number, false otherwise (boolean).
    - **Important Logic:** Uses a `try-catch` block to attempt parsing the string as a double. If successful, returns true; otherwise, catches a `NumberFormatException` and returns false.

* **`applyOperator(double a, double b, String operator)`:**
    - **Description:** Applies an arithmetic operator to two operands.
    - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
        - `operator`: The operator symbol (string).
    - **Return Values:**  The result of applying the operator to `a` and `b` (double).
    - **Important Logic:** Uses a `switch` statement to determine the operator and call the corresponding method from the `Calculator` class. Throws an exception if an unknown operator is encountered.



**5. Pseudo Code:**

```
// Class: Calculator

// Method: evaluateRpn(expression)
  1. Check if expression is null or empty.
    - If true, throw "Wyrazenie nie moze byc puste." exception.
  2. Split the expression into tokens based on whitespace.
  3. Create a stack (Deque).
  4. Iterate through each token:
    - If token is a number:
      - Parse the token as a double and push it onto the stack.
    - If token is an operator:
      - Pop two operands from the stack.
      - Apply the corresponding operator to the operands (using applyOperator method).
      - Push the result back onto the stack.
    - If token is invalid:
      - Throw "Niepoprawne wyrazenie RPN" exception.
  5. Check if there's only one value left on the stack after processing all tokens.
    - If not, throw "Niepoprawne wyrazenie RPN" exception.
  6. Return the single value remaining on the stack.



// Method: applyOperator(a, b, operator)
  1. Switch on the operator:
    - Case "+": return a + b;
    - Case "-": return a - b;
    - Case "*": return a * b;
    - Case "/": 
      - Check if b is zero.
        - If true, throw "Nie mozna dzielic przez zero." exception.
        - Otherwise, return a / b;
    - Default: Throw "Nieznany operator" exception.



```

**6. Dependencies and Libraries:**

* **Java Math Library:** Used for the `Math.pow()` method in the `power` function.


