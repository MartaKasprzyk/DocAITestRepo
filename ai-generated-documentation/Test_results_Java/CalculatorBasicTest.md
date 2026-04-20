![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## CalculatorBasicTest.java Documentation

**1. Overview:**

The `CalculatorBasicTest.java` file contains a simple unit test suite for a basic calculator. It defines a single custom assertion method (`assertEquals`) to compare expected and actual results with a specified tolerance, and then uses it to test the four fundamental arithmetic operations: addition, subtraction, multiplication, and division. 

**2. Package/module name:** `default` (no explicit package declaration)

**3. Class/file name:** `CalculatorBasicTest.java`

**4. Detailed Documentation:**

* **Method: `assertEquals(double expected, double actual, double epsilon, String message)`**
    - Description: This method compares two double values (`expected` and `actual`) for equality within a specified tolerance (`epsilon`). If the absolute difference between the two values exceeds `epsilon`, it throws an `AssertionError` with a descriptive message.
    - Parameters:
        - `expected`: The expected value (double).
        - `actual`: The actual value obtained from the calculation (double).
        - `epsilon`: The tolerance for comparison (double). A small value indicates higher precision.
        - `message`: A custom error message to be included in the `AssertionError` if the values are not equal within the tolerance.
    - Return Values: This method does not return a value; it throws an exception if the comparison fails.
    - Important Logic: 
        - Uses `Math.abs(expected - actual)` to calculate the absolute difference between the two values.
        - Compares this difference with `epsilon`. If it's greater, an `AssertionError` is thrown with the provided message and details about the expected and actual values.

* **Method: `main(String[] args)`**
    - Description: This method serves as the entry point for the test suite. It calls the `assertEquals` method to test each of the four basic arithmetic operations (addition, subtraction, multiplication, division). 
    - Parameters:
        - `args`: An array of strings representing command-line arguments (not used in this code).
    - Return Values: This method does not return a value.
    - Important Logic:
        - Performs calculations for each operation and calls `assertEquals` to verify the results against expected values.
        - Prints "CalculatorBasicTest: OK" if all tests pass, indicating successful execution of the test suite.

**5. Key Variables and Data Structures:**

* None explicitly defined in this code.


**6. Assumptions and Dependencies:**

* **Java Math Library:** The code relies on the `Math` class from Java's standard library for the `abs()` method used in calculating the difference between expected and actual values.
* **Assertions:** The code uses assertions (`assertEquals`) to verify test results. Assertions are a built-in mechanism in Java for testing and debugging, throwing an exception if a condition is not met.

**7. Equivalent Libraries in Other Languages:**

* **Python:** `unittest` module provides assertion methods like `assertEqual`, `assertNotEqual`, etc.
* **C++:**  `gtest` or `catch2` libraries offer similar assertion functionalities.



**8. Pseudo Code:**


```
// Class: CalculatorBasicTest

// Method: assertEquals(expected, actual, epsilon, message)
  1. Calculate the absolute difference between expected and actual values using Math.abs(expected - actual).
  2. Check if the absolute difference is greater than the specified tolerance (epsilon).
    - If true, throw an AssertionError with the provided message and details about the expected and actual values.

// Method: main(args)
  1. Calculate the sum of 5 and 7, and call assertEquals to compare it with 12.0, using a tolerance of 1e-9.
  2. Calculate the difference between 10 and 7, and call assertEquals to compare it with 3.0, using a tolerance of 1e-9.
  3. Calculate the product of 3 and 7, and call assertEquals to compare it with 21.0, using a tolerance of 1e-9.
  4. Calculate the quotient of 10 divided by 2, and call assertEquals to compare it with 5.0, using a tolerance of 1e-9.
  5. Print "CalculatorBasicTest: OK" if all assertions pass without throwing exceptions.



```




