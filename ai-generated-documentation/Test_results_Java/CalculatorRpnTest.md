![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## CalculatorRpnTest.java Documentation

**1. Overview:**

This Java code defines a simple unit test suite for evaluating Reverse Polish Notation (RPN) expressions. It utilizes the `evaluateRpn` method to calculate the result of an RPN expression and then compares it to the expected result using the custom `assertEquals` method. The tests cover two basic arithmetic operations: addition, subtraction, multiplication, and division.

**2. Package/module name:** `default` (no explicit package declaration)

**3. Class/file name:** `CalculatorRpnTest.java`

**4. Detailed Documentation:**

   - **`assertEquals(double expected, double actual, double epsilon, String message)`:**
     - **Description:** This static method compares two doubles (`expected` and `actual`) for equality within a specified tolerance (`epsilon`). It throws an `AssertionError` if the absolute difference between the two values exceeds `epsilon`. 
     - **Parameters:**
         - `expected`: The expected value.
         - `actual`: The calculated or obtained value.
         - `epsilon`: A small tolerance value to account for potential floating-point inaccuracies.
         - `message`: An informative message describing the test case and the reason for failure if the assertion fails.
     - **Return Values:** None. This method throws an `AssertionError` if the comparison fails.

   - **`evaluateRpn(String expression)`:**
     - **Description:** This static method evaluates a Reverse Polish Notation (RPN) expression string and returns the result as a double. 
     - **Parameters:**
         - `expression`: A string representing the RPN expression.
     - **Return Values:** The calculated result of the RPN expression as a double.
     - **Important Logic:**
        - It splits the input expression into individual tokens (numbers and operators) using whitespace as the delimiter.
        - It uses a `Deque` to store numbers during evaluation. 
        - For each token:
            - If it's an operator (+, -, *, /), it pops two numbers from the stack, performs the operation, and pushes the result back onto the stack.
            - If it's a number, it converts it to a double and pushes it onto the stack.
        - Finally, it returns the top element of the stack, which represents the final result of the RPN expression.

   - **`main(String[] args)`:**
     - **Description:** The entry point of the program. It executes two test cases using `assertEquals` to verify the correctness of the `evaluateRpn` method for different RPN expressions. 
     - **Parameters:**
         - `args`: An array of strings representing command-line arguments (not used in this code).
     - **Return Values:** None.
     - **Important Logic:**
        - Calls `assertEquals` to compare the expected result with the actual result obtained from `evaluateRpn` for two test cases.
        - Prints "CalculatorRpnTest: OK" if all tests pass successfully.



**5. Key Variables and Data Structures:**

   - **`Deque<Double> stack`:** A double-ended queue used to store numbers during the evaluation of RPN expressions. It allows efficient popping and pushing of elements from both ends.


**6. Dependencies and Libraries:**

   - **Java Standard Library:** The code relies on standard Java libraries for string manipulation (`String.split`), data structures (`ArrayDeque`), mathematical operations (`Math.abs`), and exception handling (`AssertionError`).
   - **No external dependencies:** This code does not depend on any specific third-party libraries.



**7. Assumptions and Constraints:**

   - **Valid RPN Input:** The code assumes that the input string passed to `evaluateRpn` is a valid RPN expression with correctly formatted numbers and operators.
   - **No Error Handling for Invalid Input:** The code does not include any explicit error handling for invalid RPN expressions.



**8. Pseudo Code:**

```
// Class: CalculatorRpnTest

// Method: main()
  1. Define two test cases with expected results:
    - Test Case 1: "3 4 + 2 *" - Expected Result: 14.0
    - Test Case 2: "10 3 / 1 -" - Expected Result: 2.3333333333

  2. For each test case:
    - Call the evaluateRpn method with the RPN expression as input.
    - Compare the returned result with the expected result using assertEquals method, allowing for a small tolerance (epsilon).
    - If all assertions pass, print "CalculatorRpnTest: OK" to the console.



// Method: evaluateRpn(expression)
  1. Split the RPN expression string into individual tokens based on whitespace.
  2. Create an empty double-ended queue (Deque) called 'stack'.
  3. Iterate through each token in the expression:
    - If the token is a number:
      - Convert the token to a double and push it onto the stack.
    - If the token is an operator (+, -, *, /):
      - Pop two numbers from the top of the stack (operand2 and operand1).
      - Perform the corresponding operation based on the operator.
      - Push the result back onto the stack.
  4. Return the top element of the stack, which represents the final result of the RPN expression.



```