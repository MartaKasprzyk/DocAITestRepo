![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## CalculatorBasicTest.java Documentation

**1. Overview:**

The `CalculatorBasicTest.java` file contains a simple unit test suite for a basic calculator. It defines a single custom assertion method (`assertEquals`) to compare expected and actual results with a specified tolerance. The `main` method then uses this assertion method to test four fundamental arithmetic operations: addition, subtraction, multiplication, and division.

**2. Package/module name:**  `default` (no explicit package declaration)

**3. Class/file name:** `CalculatorBasicTest.java`

**4. Detailed Documentation:**

* **Method: `assertEquals(double expected, double actual, double epsilon, String message)`**
    - Description: This method compares two double values (`expected` and `actual`) for equality within a specified tolerance (`epsilon`). If the absolute difference between the two values exceeds `epsilon`, it throws an `AssertionError` with a custom message.
    - Parameters:
        - `expected`: The expected value.
        - `actual`: The actual value obtained from the calculation.
        - `epsilon`: A small tolerance value to account for potential rounding errors in floating-point calculations.
        - `message`: A descriptive message that will be included in the `AssertionError` if the values are not equal within the tolerance.
    - Return Values: None (throws an exception on failure).
    - Important Logic: 
        - Uses `Math.abs(expected - actual)` to calculate the absolute difference between the two values.
        - If the difference is greater than `epsilon`, it throws an `AssertionError` with the provided message and the expected, actual, and epsilon values for debugging purposes.

* **Method: `main(String[] args)`**
    - Description: This method serves as the entry point for the test suite. It calls the `assertEquals` method to test four basic arithmetic operations (addition, subtraction, multiplication, and division) with predefined expected results and tolerance values. 
    - Parameters:
        - `args`: An array of strings representing command-line arguments (not used in this code).
    - Return Values: None.
    - Important Logic:
        - Calls `assertEquals` for each arithmetic operation, providing the expected result, calculated result, tolerance value, and a descriptive message for each test case.
        - Prints "CalculatorBasicTest: OK" to the console if all tests pass successfully.

**5. Key Variables and Data Structures:**

* None explicitly defined in this code.


**6. Dependencies and Libraries:**

* This code relies on Java's built-in `Math` class for mathematical operations (e.g., `abs()`).
* In other languages, equivalent functionality can be achieved using:
    - **Python:** `abs()` function from the standard library.
    - **C++:** `std::abs()` function from the `<cmath>` header.

**7. Pseudo Code:**



```
// Class: CalculatorBasicTest

// Method: assertEquals(expected, actual, epsilon, message)
  1. Calculate the absolute difference between expected and actual values using Math.abs(expected - actual).
  2. Check if the absolute difference is greater than epsilon.
    - If true:
      - Throw an AssertionError with the provided message, including expected, actual, and epsilon values for debugging.

// Method: main(args)
  1. Call assertEquals to test addition:
    - Expected result: 12.0
    - Actual result: 5 + 7
    - Epsilon: 1e-9
    - Message: "addition failed"
  2. Call assertEquals to test subtraction:
    - Expected result: 3.0
    - Actual result: 10 - 7
    - Epsilon: 1e-9
    - Message: "subtraction failed"
  3. Call assertEquals to test multiplication:
    - Expected result: 21.0
    - Actual result: 3 * 7
    - Epsilon: 1e-9
    - Message: "multiplication failed"
  4. Call assertEquals to test division:
    - Expected result: 5.0
    - Actual result: 10.0 / 2.0
    - Epsilon: 1e-9
    - Message: "division failed"
  5. Print "CalculatorBasicTest: OK" if all assertions pass without throwing exceptions.



```




