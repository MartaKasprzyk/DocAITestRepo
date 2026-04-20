![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## CalculatorEdgeCaseTest.java Documentation

**1. Overview:**

The `CalculatorEdgeCaseTest.java` file contains a unit test suite designed to specifically test edge cases within a calculator implementation. It focuses on scenarios that could potentially lead to errors or unexpected behavior, such as division by zero and calculating factorials of negative numbers. The tests utilize custom assertion methods (`assertThrows`) to verify that the expected exceptions are thrown in these problematic situations.

**2. Package/module name:** `default` (no explicit package declaration)

**3. Class/file name:** `CalculatorEdgeCaseTest.java`

**4. Detailed Documentation:**

* **Method: `assertThrows(Runnable operation, String message)`**
    - Description: This method is a custom assertion helper designed to verify that a specific exception is thrown when a given operation (`operation`) is executed. 
    - Parameters:
        - `operation`: A `Runnable` object representing the code block to be executed.
        - `message`: A descriptive message explaining the expected exception scenario.
    - Return Values: None (throws an AssertionError if the expected exception is not thrown).
    - Important Logic:
        - Encloses the provided `operation` within a `try-catch` block.
        - If the `operation` executes successfully without throwing an exception, it throws an `AssertionError` with the provided message indicating that the expected exception was not thrown.
        - If an `IllegalArgumentException` is caught, it's considered a successful test as it confirms the expected exception handling.

* **Method: `safeDivide(double a, double b)`**
    - Description: This method performs division between two numbers (`a` and `b`) while ensuring that division by zero is handled gracefully.
    - Parameters:
        - `a`: The numerator (dividend).
        - `b`: The denominator (divisor).
    - Return Values: A double representing the result of the division if `b` is not zero.
    - Important Logic:
        - Checks if `b` is equal to zero.
        - If `b` is zero, it throws an `IllegalArgumentException` with the message "Cannot divide by zero".
        - If `b` is not zero, it performs the division (`a / b`) and returns the result.

* **Method: `factorial(int n)`**
    - Description: This method calculates the factorial of a non-negative integer (`n`).
    - Parameters:
        - `n`: The integer for which to calculate the factorial.
    - Return Values: A long representing the factorial of `n`.
    - Important Logic:
        - Checks if `n` is negative.
        - If `n` is negative, it throws an `IllegalArgumentException` with the message "n must be >= 0".
        - If `n` is non-negative, it initializes a `result` variable to 1 and iterates from 2 to `n`, multiplying `result` by each number in the loop. Finally, it returns the calculated `result`.

* **Method: `main(String[] args)`**
    - Description: This method serves as the entry point for the test suite. It calls `assertThrows` to test two edge cases: division by zero and calculating a factorial of a negative number.
    - Parameters:
        - `args`: An array of strings representing command-line arguments (not used in this code).
    - Return Values: None.
    - Important Logic:
        - Calls `assertThrows` with a lambda expression that calls `safeDivide(10, 0)` to test division by zero.
        - Calls `assertThrows` with a lambda expression that calls `factorial(-1)` to test calculating a factorial of a negative number.
        - Prints "CalculatorEdgeCaseTest: OK" if all assertions pass without throwing exceptions.



**5. Pseudo Code:**

```
// Class: CalculatorEdgeCaseTest

// Method: assertThrows(operation, message)
  1. Try to execute the provided operation.
    - If an IllegalArgumentException is thrown:
      - The test passes.
    - Otherwise:
      - Throw an AssertionError with the provided message indicating that the expected exception was not thrown.

// Method: safeDivide(a, b)
  1. Check if b (denominator) is equal to 0.
    - If true:
      - Throw an IllegalArgumentException with the message "Cannot divide by zero".
    - Otherwise:
      - Return a / b.

// Method: factorial(n)
  1. Check if n (input integer) is negative.
    - If true:
      - Throw an IllegalArgumentException with the message "n must be >= 0".
    - Otherwise:
      1. Initialize result to 1.
      2. Iterate from 2 to n:
        - Multiply result by the current number in the loop.
      3. Return the calculated result.

// Method: main(args)
  1. Call assertThrows with a lambda expression that calls safeDivide(10, 0) and the message "division by zero should throw".
  2. Call assertThrows with a lambda expression that calls factorial(-1) and the message "negative factorial should throw".
  3. Print "CalculatorEdgeCaseTest: OK" if all assertions pass without throwing exceptions.



```

**6. Dependencies and Libraries:**


* This code relies on Java's built-in exception handling mechanisms (`try-catch` blocks, `IllegalArgumentException`). 
* In other languages, equivalent functionality can be achieved using:
    - **Python:** `try-except` blocks, `ValueError` or custom exceptions.
    - **C++:** `try-catch` blocks, `std::exception` hierarchy.



