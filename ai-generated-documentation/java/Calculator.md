![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Calculator.java Documentation

**1. Overview:**

The `Calculator.java` file implements a simple calculator with various arithmetic operations, including basic arithmetic (+, -, *, /), exponentiation (power), factorial calculation, greatest common divisor (GCD) and least common multiple (LCM) calculations, and an RPN (Reverse Polish Notation) evaluator. 

**2. Package/Module Name:**  `default` (no explicit package declared)

**3. Class/File Name:** `Calculator.java`

**4. Detailed Documentation:**

* **Function: `add(double a, double b)`**
    - **Description:** Adds two double-precision floating-point numbers.
    - **Parameters:**
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:** 
        - The sum of `a` and `b` (double).
    - **Important Logic:**  Performs a simple addition operation.

* **Function: `subtract(double a, double b)`**
    - **Description:** Subtracts the second operand from the first.
    - **Parameters:**
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:** 
        - The difference between `a` and `b` (double).
    - **Important Logic:** Performs a simple subtraction operation.

* **Function: `multiply(double a, double b)`**
    - **Description:** Multiplies two double-precision floating-point numbers.
    - **Parameters:**
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:** 
        - The product of `a` and `b` (double).
    - **Important Logic:** Performs a simple multiplication operation.

* **Function: `divide(double a, double b)`**
    - **Description:** Divides the first operand by the second.
    - **Parameters:**
        - `a`: The dividend (double).
        - `b`: The divisor (double).
    - **Return Values:** 
        - The result of dividing `a` by `b` (double).
    - **Important Logic:** Checks if the divisor (`b`) is zero. If it is, throws an `IllegalArgumentException` with a message "Nie mozna dzielic przez zero." (You cannot divide by zero.) Otherwise, performs the division operation.

* **Function: `power(double base, int exponent)`**
    - **Description:** Calculates the result of raising the base to the given exponent.
    - **Parameters:**
        - `base`: The base number (double).
        - `exponent`: The exponent (int).
    - **Return Values:** 
        - The result of `base` raised to the power of `exponent` (double).
    - **Important Logic:** Uses the `Math.pow()` method from the Java Math library to calculate the power.

* **Function: `factorial(int n)`**
    - **Description:** Calculates the factorial of a non-negative integer.
    - **Parameters:**
        - `n`: The integer for which to calculate the factorial (int).
    - **Return Values:** 
        - The factorial of `n` (long).
    - **Important Logic:** Throws an `IllegalArgumentException` if `n` is negative, as factorials are not defined for negative numbers. Otherwise, it iterates from 2 to `n`, multiplying the result by each number in the sequence.

* **Function: `gcd(int a, int b)`**
    - **Description:** Calculates the greatest common divisor (GCD) of two integers using Euclid's algorithm.
    - **Parameters:**
        - `a`: The first integer (int).
        - `b`: The second integer (int).
    - **Return Values:** 
        - The GCD of `a` and `b` (int).
    - **Important Logic:** Uses Euclid's algorithm to iteratively find the remainder until it reaches zero. The last non-zero remainder is the GCD.

* **Function: `lcm(int a, int b)`**
    - **Description:** Calculates the least common multiple (LCM) of two integers.
    - **Parameters:**
        - `a`: The first integer (int).
        - `b`: The second integer (int).
    - **Return Values:** 
        - The LCM of `a` and `b` (int).
    - **Important Logic:** Calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

* **Function: `evaluateRpn(String expression)`**
    - **Description:** Evaluates a mathematical expression in Reverse Polish Notation (RPN).
    - **Parameters:**
        - `expression`: The RPN expression as a string.
    - **Return Values:** 
        - The result of evaluating the RPN expression (double).
    - **Important Logic:**
        1. Checks if the input expression is valid and not empty.
        2. Splits the expression into tokens based on whitespace.
        3. Uses a stack to store operands and perform operations based on the operator tokens encountered.
        4. Throws an exception if there are insufficient operands for an operator or if the final stack does not contain a single result.



* **Function: `isNumber(String token)`**
    - **Description:** Checks if a given string represents a valid double-precision floating-point number.
    - **Parameters:**
        - `token`: The string to check (String).
    - **Return Values:** 
        - True if the string is a valid number, false otherwise (boolean).
    - **Important Logic:** Uses a try-catch block to attempt parsing the string as a double. If successful, it returns true; otherwise, it returns false.

* **Function: `applyOperator(double a, double b, String operator)`**
    - **Description:** Applies an arithmetic operation based on the given operator to two operands.
    - **Parameters:**
        - `a`: The first operand (double).
        - `b`: The second operand (double).
        - `operator`: The arithmetic operator as a string ("+", "-", "*", "/").
    - **Return Values:** 
        - The result of the operation (double).
    - **Important Logic:** Uses a switch statement to determine the appropriate operation based on the operator and performs the calculation accordingly. Throws an exception if an unknown operator is encountered.



**5. Pseudo Code:**

```
// Class: Calculator

// Method: evaluateRpn(expression)
  1. Check if expression is null or empty. 
    - If true, throw "Wyrazenie nie moze byc puste." (Expression cannot be empty.) exception.
  2. Create a stack of doubles.
  3. Split the expression into tokens based on whitespace.
  4. Iterate through each token:
    - If token is a number:
      - Push the parsed double value onto the stack.
    - If token is an operator:
      - Pop the top two values from the stack (b and a).
      - Apply the operator to a and b using applyOperator(a, b, token).
      - Push the result back onto the stack.
  5. Check if there's only one value left on the stack after processing all tokens.
    - If not, throw "Niepoprawne wyrazenie RPN: pozostaly dodatkowe wartosci na stosie." (Invalid RPN expression: remaining values on the stack.) exception.
  6. Return the single value remaining on the stack as the result.



// Method: applyOperator(a, b, operator)
  1. Switch on the operator:
    - Case "+": return a + b;
    - Case "-": return a - b;
    - Case "*": return a * b;
    - Case "/": 
      - Check if b is zero.
        - If true, throw "Nie mozna dzielic przez zero." (Cannot divide by zero.) exception.
      - Otherwise, return a / b;
    - Default: Throw "Nieznany operator: " + operator (Unknown operator: ...) exception.



```

**6. Dependencies and Libraries:**

* **Java Math Library:** Used for the `Math.pow()` method in the `power` function.


