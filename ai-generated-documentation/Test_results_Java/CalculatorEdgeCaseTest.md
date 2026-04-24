![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## CalculatorEdgeCaseTest.java Documentation

**1. Overview:**

This Java code defines a unit test suite for a basic calculator with a focus on handling edge cases and potential errors. It includes functions to safely perform division and calculate factorials, along with assertions to verify that exceptions are thrown in expected scenarios (division by zero, negative factorial). 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** CalculatorEdgeCaseTest.java

**4. Detailed Documentation:**

   - **`assertThrows(Runnable operation, String message)`:**
     - **Description:** This method is used to test that a specific `operation` throws an `IllegalArgumentException`. It attempts to execute the provided `operation`, and if it completes successfully without throwing an exception, it throws an `AssertionError` indicating that the expected exception was not thrown. If an `IllegalArgumentException` is caught, it's considered successful.
     - **Parameters:**
         - `operation`: A `Runnable` object representing the code to be executed.
         - `message`: A descriptive message to be included in the `AssertionError` if the operation completes successfully without throwing an exception.
     - **Return Values:** None. It throws either an `AssertionError` or catches and handles an `IllegalArgumentException`.
     - **Important Logic:** 
        - Uses a `try-catch` block to execute the `operation` and handle potential exceptions.
        - If no exception is thrown, it indicates a failure, and an `AssertionError` is thrown with the provided message.

   - **`safeDivide(double a, double b)`:**
     - **Description:** This method performs division of two doubles (`a` and `b`) while handling the edge case of division by zero. 
     - **Parameters:**
         - `a`: The dividend (the number being divided).
         - `b`: The divisor (the number dividing into `a`).
     - **Return Values:** Returns the result of the division (`a / b`) if `b` is not zero.
     - **Important Logic:** 
        - Checks if `b` is equal to zero. If it is, an `IllegalArgumentException` is thrown with the message "Cannot divide by zero". Otherwise, it performs the division and returns the result.

   - **`factorial(int n)`:**
     - **Description:** This method calculates the factorial of a non-negative integer (`n`). 
     - **Parameters:**
         - `n`: The integer for which to calculate the factorial.
     - **Return Values:** Returns the factorial of `n` as a `long`.
     - **Important Logic:** 
        - Checks if `n` is negative. If it is, an `IllegalArgumentException` is thrown with the message "n must be >= 0". Otherwise, it iterates from 2 to `n`, multiplying the result by each number in the loop.

   - **`main(String[] args)`:**
     - **Description:** The main method serves as the entry point for the program. It calls `assertThrows` twice to test the edge case handling of `safeDivide` and `factorial`. If both assertions pass, it prints "CalculatorEdgeCaseTest: OK".
     - **Parameters:** 
         - `args`: An array of strings representing command-line arguments, which are not used in this case.
     - **Return Values:** None.

**5. Key Variables and Data Structures:**

   - `result`: A `long` variable used to store the factorial result in the `factorial` method.


**6. Dependencies and Libraries:**

   - This code relies on standard Java libraries:
      - `Math`: For mathematical operations like `abs()`.
      - `System`: For printing output to the console using `System.out.println()`.



**7. Assumptions and Constraints:**

   - The code assumes a standard Java runtime environment is available for execution.




**8. Pseudo Code:**


```
// Class: CalculatorEdgeCaseTest

// Method: assertThrows(Runnable operation, String message)
  1. Try to execute the provided `operation`.
  2. If the `operation` completes successfully without throwing an exception:
    - Throw an AssertionError with the provided `message`, indicating that the expected exception was not thrown.
  3. If an IllegalArgumentException is caught:
    - Consider this a successful test case.

// Method: safeDivide(double a, double b)
  1. Check if `b` (the divisor) is equal to 0.0.
  2. If `b` is 0.0:
    - Throw an IllegalArgumentException with the message "Cannot divide by zero".
  3. Otherwise:
    - Calculate `a / b`.
    - Return the result of the division.

// Method: factorial(int n)
  1. Check if `n` (the input integer) is negative.
  2. If `n` is negative:
    - Throw an IllegalArgumentException with the message "n must be >= 0".
  3. Otherwise:
    - Initialize a variable `result` to 1.
    - Iterate from 2 to `n`:
      - Multiply `result` by the current loop counter (`i`).
    - Return the final value of `result`.

// Method: main(String[] args)
  1. Call `assertThrows` with a lambda expression that calls `safeDivide(10, 0)` and the message "division by zero should throw".
  2. Call `assertThrows` with a lambda expression that calls `factorial(-1)` and the message "negative factorial should throw".
  3. Print "CalculatorEdgeCaseTest: OK" to the console if both assertions pass without throwing exceptions.



``` 




