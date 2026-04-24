![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## CalculatorRpnTest.java Documentation

**1. Overview:**

This Java code defines a unit test suite for a Reverse Polish Notation (RPN) calculator. It includes functions to evaluate RPN expressions and assert that the results match expected values. The `evaluateRpn` function implements the core logic of evaluating an RPN expression using a stack data structure. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** CalculatorRpnTest.java

**4. Detailed Documentation:**

   - **`assertEquals(double expected, double actual, double epsilon, String message)`:**
     - **Description:** This method is used to compare two doubles (`expected` and `actual`) for equality within a specified tolerance (`epsilon`). It throws an `AssertionError` if the absolute difference between the two values exceeds `epsilon`. 
     - **Parameters:**
         - `expected`: The expected value.
         - `actual`: The actual value obtained from the calculation.
         - `epsilon`: The allowed tolerance for comparison.
         - `message`: A descriptive message to be included in the `AssertionError` if the values are not equal within the tolerance.
     - **Return Values:** None. It throws an `AssertionError` if the values are not equal within the tolerance.

   - **`evaluateRpn(String expression)`:**
     - **Description:** This method evaluates a Reverse Polish Notation (RPN) expression string and returns the result as a double. 
     - **Parameters:**
         - `expression`: A string representing the RPN expression.
     - **Return Values:** Returns the result of evaluating the RPN expression as a `double`.
     - **Important Logic:**
        1. Creates a `Deque` (Double-ended queue) called `stack` to store operands during evaluation.
        2. Splits the input `expression` into an array of tokens using whitespace as the delimiter.
        3. Iterates through each token in the array:
           - If the token is a mathematical operator (`+`, `-`, `*`, `/`):
              - Pops two operands from the `stack`.
              - Performs the corresponding operation on the operands.
              - Pushes the result back onto the `stack`.
           - Otherwise (the token is a number):
              - Converts the token to a double and pushes it onto the `stack`.
        4. After processing all tokens, pops the final result from the `stack` and returns it.

   - **`main(String[] args)`:**
     - **Description:** The main method serves as the entry point for the program. It calls `evaluateRpn` with two sample RPN expressions and uses `assertEquals` to verify that the calculated results match the expected values. If both assertions pass, it prints "CalculatorRpnTest: OK" to indicate successful testing.
     - **Parameters:** 
         - `args`: An array of strings representing command-line arguments, which are not used in this case.
     - **Return Values:** None.



**5. Key Variables and Data Structures:**

   - `stack`: A `Deque` (Double-ended queue) of `double` values used to store operands during RPN evaluation.


**6. Dependencies and Libraries:**

   - This code relies on standard Java libraries:
      - `java.util.ArrayDeque`: Used for implementing the `Deque` data structure.



**7. Assumptions and Constraints:**

   - The code assumes a standard Java runtime environment is available for execution.
   - It assumes that the input RPN expressions are valid and follow the correct syntax.


**8. Pseudo Code:**

```
// Class: CalculatorRpnTest

// Method: assertEquals(expected, actual, epsilon, message)
  1. Calculate the absolute difference between expected and actual values.
  2. If the absolute difference is greater than epsilon:
    - Throw an AssertionError with the provided message.

// Method: evaluateRpn(expression)
  1. Create a new Deque called "stack".
  2. Split the input expression into tokens using whitespace as a delimiter.
  3. Iterate through each token in the array:
    - If the token is a "+" operator:
      - Pop two operands from the stack.
      - Add the operands and push the result back onto the stack.
    - If the token is a "-" operator:
      - Pop two operands from the stack.
      - Subtract the second operand from the first and push the result back onto the stack.
    - If the token is a "*" operator:
      - Pop two operands from the stack.
      - Multiply the operands and push the result back onto the stack.
    - If the token is a "/" operator:
      - Pop two operands from the stack.
      - Divide the first operand by the second and push the result back onto the stack.
    - Otherwise (the token is a number):
      - Convert the token to a double and push it onto the stack.
  4. Pop the top element from the stack, which represents the final result of the RPN expression.
  5. Return the result.

// Method: main(args)
  1. Call evaluateRpn with two sample RPN expressions.
  2. For each evaluated expression:
    - Compare the calculated result to the expected value using assertEquals.
  3. Print "CalculatorRpnTest: OK" if all assertions pass.



``` 




