![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Documentation for Calculator.java

**1. Overview:**

This Java program implements a simple calculator with various arithmetic operations, including addition, subtraction, multiplication, division, exponentiation, factorial calculation, greatest common divisor (GCD), least common multiple (LCM), and Reverse Polish Notation (RPN) evaluation. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** Calculator.java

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
    - **Return Values:** The difference between `a` and `b` (double).
    - **Important Logic:** Performs a simple subtraction operation.

* **`multiply(double a, double b)`:**
    - **Description:** Multiplies two double-precision floating-point numbers.
    - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
    - **Return Values:** The product of `a` and `b` (double).
    - **Important Logic:** Performs a simple multiplication operation.

* **`divide(double a, double b)`:**
    - **Description:** Divides the first operand by the second.
    - **Parameters:** 
        - `a`: The dividend (double).
        - `b`: The divisor (double).
    - **Return Values:** The quotient of `a` divided by `b` (double).
    - **Important Logic:** Checks if the divisor (`b`) is zero. If it is, throws an `IllegalArgumentException` with the message "Nie mozna dzielic przez zero." Otherwise, performs the division operation.

* **`power(double base, int exponent)`:**
    - **Description:** Calculates the result of raising a base to a given exponent.
    - **Parameters:** 
        - `base`: The base number (double).
        - `exponent`: The exponent (int).
    - **Return Values:** The result of `base` raised to the power of `exponent` (double).
    - **Important Logic:** Uses the `Math.pow()` method from the Java Math library to calculate the power.

* **`factorial(int n)`:**
    - **Description:** Calculates the factorial of a non-negative integer.
    - **Parameters:** 
        - `n`: The integer for which to calculate the factorial (int).
    - **Return Values:** The factorial of `n` (long).
    - **Important Logic:** Throws an `IllegalArgumentException` if `n` is negative. Otherwise, iterates from 2 to `n`, multiplying each number into a running total (`result`).

* **`gcd(int a, int b)`:**
    - **Description:** Calculates the greatest common divisor (GCD) of two integers using Euclid's algorithm.
    - **Parameters:** 
        - `a`: The first integer (int).
        - `b`: The second integer (int).
    - **Return Values:** The GCD of `a` and `b` (int).
    - **Important Logic:** Uses Euclid's algorithm to iteratively find the remainder until it reaches zero. The last non-zero remainder is the GCD.

* **`lcm(int a, int b)`:**
    - **Description:** Calculates the least common multiple (LCM) of two integers.
    - **Parameters:** 
        - `a`: The first integer (int).
        - `b`: The second integer (int).
    - **Return Values:** The LCM of `a` and `b` (int).
    - **Important Logic:** Calculates the LCM using the formula: LCM(a, b) = |a * b| / GCD(a, b).

* **`evaluateRpn(String expression)`:**
    - **Description:** Evaluates a mathematical expression in Reverse Polish Notation (RPN).
    - **Parameters:** 
        - `expression`: The RPN expression as a string.
    - **Return Values:** The result of evaluating the RPN expression (double).
    - **Important Logic:**
        1. Checks if the input expression is valid and not empty.
        2. Splits the expression into tokens based on whitespace.
        3. Uses a stack to store operands and perform operations based on the operator tokens encountered.
        4. Throws an `IllegalArgumentException` for invalid RPN expressions or insufficient operands.

* **`isNumber(String token)`:**
    - **Description:** Checks if a given string represents a valid double-precision floating-point number.
    - **Parameters:** 
        - `token`: The string to check (String).
    - **Return Values:** True if the string is a valid number, false otherwise (boolean).
    - **Important Logic:** Uses a try-catch block to attempt parsing the string as a double. If successful, it returns true; otherwise, it returns false.

* **`applyOperator(double a, double b, String operator)`:**
    - **Description:** Applies an arithmetic operation based on the given operator to two operands.
    - **Parameters:** 
        - `a`: The first operand (double).
        - `b`: The second operand (double).
        - `operator`: The arithmetic operator (+, -, *, /) (String).
    - **Return Values:** The result of the operation (double).
    - **Important Logic:** Uses a switch statement to determine the appropriate operation based on the operator and calls the corresponding method from the Calculator class. Throws an `IllegalArgumentException` for unknown operators.



**5. Pseudo Code:**

```
// Class: Calculator

// Method: evaluateRpn(expression)
  1. Check if expression is null or empty. 
    - If true, throw "Invalid RPN expression" exception.
  2. Create a stack to store operands.
  3. Split the expression into tokens based on whitespace.
  4. Iterate through each token:
    - If token is a number:
      - Push the parsed double value onto the stack.
    - If token is an operator:
      - Check if there are at least two operands on the stack.
        - If not, throw "Insufficient operands for operator" exception.
      - Pop the top two operands from the stack (b and a).
      - Apply the operator to a and b using applyOperator(a, b, token).
      - Push the result back onto the stack.
  5. After processing all tokens:
    - Check if there is exactly one element left on the stack.
      - If not, throw "Invalid RPN expression" exception.
    - The remaining element on the stack is the final result. Return it.



// Method: applyOperator(a, b, operator)
  1. Switch on the operator:
    - Case "+": return a + b;
    - Case "-": return a - b;
    - Case "*": return a * b;
    - Case "/": 
      - Check if b is zero.
        - If true, throw "Division by zero" exception.
      - Otherwise, return a / b;
    - Default: Throw "Unknown operator" exception.



```

**6. Dependencies and Libraries:**

* **java.util.ArrayDeque:** Used for implementing the stack data structure in the `evaluateRpn` method.
* **java.util.Deque:** Interface for the stack data structure.
* **java.lang.Math:** Provides mathematical functions like `pow()` used in the `power` method.



