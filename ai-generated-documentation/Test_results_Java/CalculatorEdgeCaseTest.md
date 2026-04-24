![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## CalculatorEdgeCaseTest.java Documentation

**1. Overview:**

This Java code defines a test suite specifically designed to verify how the `Calculator` class (not shown in the provided code) handles edge cases and potential errors. It focuses on testing scenarios like division by zero and calculating factorials for negative numbers, which can lead to unexpected behavior or exceptions. The tests utilize custom assertion methods (`assertThrows`) to ensure that expected exceptions are thrown in these problematic situations.

**2. Package/module name:** `default` (no explicit package declaration)

**3. Class/file name:** `CalculatorEdgeCaseTest.java`

**4. Detailed Documentation:**

   - **`assertThrows(Runnable operation, String message)`:**
     - **Description:** This static method is used to test if a specific operation (`operation`) throws the expected exception (`IllegalArgumentException`). It wraps the provided `operation` in a try-catch block and asserts that an `IllegalArgumentException` is caught. If no exception is thrown, it throws an `AssertionError` with the provided message indicating the failure.
     - **Parameters:**
         - `operation`: A `Runnable` object representing the code snippet to be executed.
         - `message`: A descriptive string explaining the expected exception scenario.
     - **Return Values:** None. This method throws an `AssertionError` if the expected exception is not thrown.
     - **Important Logic:** 
        - It uses a try-catch block to handle potential exceptions during the execution of the provided `operation`.
        - If an `IllegalArgumentException` is caught, it's considered successful, and no further action is taken.
        - If any other exception occurs or no exception is thrown at all, it throws an `AssertionError` with the provided message.

   - **`safeDivide(double a, double b)`:**
     - **Description:** This static method performs division (`a / b`) but includes error handling to prevent division by zero. 
     - **Parameters:**
         - `a`: The numerator of the division operation.
         - `b`: The denominator of the division operation.
     - **Return Values:** The result of the division (`a / b`) if `b` is not zero.
     - **Important Logic:** 
        - It first checks if `b` (the denominator) is equal to zero.
        - If `b` is zero, it throws an `IllegalArgumentException` with the message "Cannot divide by zero".
        - If `b` is not zero, it proceeds with the division and returns the result.

   - **`factorial(int n)`:**
     - **Description:** This static method calculates the factorial of a non-negative integer (`n`). 
     - **Parameters:**
         - `n`: The integer for which to calculate the factorial.
     - **Return Values:** The factorial of `n` as a long integer.
     - **Important Logic:** 
        - It first checks if `n` is negative. If it is, it throws an `IllegalArgumentException` with the message "n must be >= 0".
        - If `n` is non-negative, it initializes a variable `result` to 1 and iterates from 2 to `n`, multiplying `result` by each number in the loop. This effectively calculates the factorial.



   - **`main(String[] args)`:**
     - **Description:** The entry point of the program. It executes two test cases using `assertThrows`: one for division by zero and another for calculating a negative factorial. 
     - **Parameters:**
         - `args`: An array of strings representing command-line arguments (not used in this code).
     - **Return Values:** None.
     - **Important Logic:**
        - Calls `assertThrows` to test the `safeDivide` method with division by zero and prints a message if the test passes.
        - Calls `assertThrows` to test the `factorial` method with a negative input and prints a message if the test passes.
        - Prints "CalculatorEdgeCaseTest: OK" to the console if all tests complete successfully without throwing any exceptions.

**5. Key Variables and Data Structures:**

   - None explicitly defined within the code.



**6. Dependencies and Libraries:**

   - **Java Standard Library:** The code relies on standard Java libraries for exception handling (`IllegalArgumentException`), string manipulation, and basic arithmetic operations.
   - **No external dependencies:** This code does not depend on any specific third-party libraries.


**7. Assumptions and Constraints:**

   - **Calculator Implementation:** This test suite assumes the existence of a separate `Calculator` class (not shown) that provides the functionality for division and factorial calculation. It only tests the edge case handling within these methods.
   - **Input Validation:** The code assumes that any input values passed to the `safeDivide` and `factorial` methods are valid integers or doubles.



**8. Pseudo Code:**

```
// Class: CalculatorEdgeCaseTest

// Method: main()
  1. Call assertThrows for division by zero test:
    - Pass a Runnable operation that calls safeDivide(10, 0)
    - Provide the message "division by zero should throw"
  2. Call assertThrows for negative factorial test:
    - Pass a Runnable operation that calls factorial(-1)
    - Provide the message "negative factorial should throw"
  3. If both assertThrows calls complete without throwing an exception:
    - Print "CalculatorEdgeCaseTest: OK" to the console



```