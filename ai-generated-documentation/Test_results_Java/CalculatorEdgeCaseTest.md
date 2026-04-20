![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## CalculatorEdgeCaseTest.java Documentation

**1. Overview:**

The `CalculatorEdgeCaseTest.java` file contains a unit test suite designed to specifically test edge cases within a calculator implementation. It focuses on scenarios that could potentially lead to errors or unexpected behavior, such as division by zero and calculating factorials for negative numbers. The tests utilize custom assertion methods (`assertThrows`) to verify that the expected exceptions are thrown in these problematic situations.

**2. Package/module name:** `default` (no explicit package declaration)

**3. Class/file name:** `CalculatorEdgeCaseTest.java`

**4. Detailed Documentation:**

* **Method: `assertThrows(Runnable operation, String message)`**
    - Description: This method is a custom assertion function designed to verify that a specific exception is thrown when a given operation (`operation`) is executed. 
    - Parameters:
        - `operation`: A `Runnable` object representing the code block to be executed.
        - `message`: A descriptive string message explaining the expected exception scenario.
    - Return Values: This method does not return a value; it throws an `AssertionError` if the expected exception is not thrown.
    - Important Logic:
        - Encloses the execution of the provided `operation` within a `try-catch` block.
        - If the `operation` completes successfully without throwing an exception, it throws an `AssertionError` indicating that the expected exception was not encountered.
        - If an `IllegalArgumentException` is caught, it's considered a successful test as it confirms the expected exception handling.

* **Method: `safeDivide(double a, double b)`**
    - Description: This method performs division of two doubles (`a` and `b`) while ensuring that division by zero is handled gracefully.
    - Parameters:
        - `a`: The dividend (numerator) (double).
        - `b`: The divisor (denominator) (double).
    - Return Values: Returns the result of the division (`a / b`) if `b` is not zero.
    - Important Logic:
        - Checks if `b` is equal to 0.0.
        - If `b` is zero, it throws an `IllegalArgumentException` with the message "Cannot divide by zero".
        - If `b` is not zero, it performs the division and returns the result.

* **Method: `factorial(int n)`**
    - Description: This method calculates the factorial of a non-negative integer (`n`).
    - Parameters:
        - `n`: The integer for which to calculate the factorial (int).
    - Return Values: Returns the factorial of `n` as a long value.
    - Important Logic:
        - Checks if `n` is less than 0.
        - If `n` is negative, it throws an `IllegalArgumentException` with the message "n must be >= 0".
        - If `n` is non-negative, it initializes a `result` variable to 1 and iterates from 2 to `n`, multiplying `result` by each value in the loop. Finally, it returns the calculated factorial (`result`).

* **Method: `main(String[] args)`**
    - Description: This method serves as the entry point for the test suite. It calls `assertThrows` to verify that division by zero and calculating factorials for negative numbers throw the expected exceptions.
    - Parameters:
        - `args`: An array of strings representing command-line arguments (not used in this code).
    - Return Values: This method does not return a value.
    - Important Logic:
        - Calls `assertThrows` with a lambda expression that executes `safeDivide(10, 0)`, expecting an `IllegalArgumentException`.
        - Calls `assertThrows` with a lambda expression that executes `factorial(-1)`, expecting an `IllegalArgumentException`.
        - Prints "CalculatorEdgeCaseTest: OK" if all assertions pass without throwing exceptions.



**5. Pseudo Code:**

```
// Class: CalculatorEdgeCaseTest

// Method: assertThrows(operation, message)
  1. Try to execute the provided operation.
    - If an exception is thrown during execution:
      - Check if the thrown exception is of type IllegalArgumentException.
        - If true, consider the test successful and exit the method.
      - Otherwise, throw an AssertionError with a message indicating that the expected exception was not thrown.
    - If no exception is thrown:
      - Throw an AssertionError with a message indicating that the expected exception was not thrown.

// Method: safeDivide(a, b)
  1. Check if the divisor (b) is equal to zero.
    - If true:
      - Throw an IllegalArgumentException with the message "Cannot divide by zero".
    - Otherwise:
      - Calculate a / b and return the result.

// Method: factorial(n)
  1. Check if n is less than 0.
    - If true:
      - Throw an IllegalArgumentException with the message "n must be >= 0".
    - Otherwise:
      - Initialize a variable 'result' to 1.
      - Iterate from 2 to n, multiplying 'result' by each value in the loop.
      - Return the calculated factorial (result).

// Method: main(args)
  1. Call assertThrows with a lambda expression that executes safeDivide(10, 0), expecting an IllegalArgumentException.
  2. Call assertThrows with a lambda expression that executes factorial(-1), expecting an IllegalArgumentException.
  3. Print "CalculatorEdgeCaseTest: OK" if all assertions pass without throwing exceptions.



```

**6. Dependencies and Libraries:**


* **Java Standard Library:** The code relies on the Java standard library for basic functionalities like exception handling, arithmetic operations, and string manipulation. 
* **No external libraries are explicitly used.**




