![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for Test_results_Java package

This documentation provides a comprehensive overview of the Test_results_Java package, which contains unit tests for various calculator functionalities. The package includes three main test suites: `CalculatorBasicTest`, `CalculatorEdgeCaseTest`, and `CalculatorRpnTest`. 

`CalculatorBasicTest` focuses on verifying basic arithmetic operations (addition, subtraction, multiplication, division) using the standard Java assertion methods. It ensures that these operations produce the expected results within a specified tolerance for floating-point precision.

`CalculatorEdgeCaseTest` specifically targets edge cases and potential errors in the calculator implementation. It tests scenarios like division by zero and calculating factorials for negative numbers, ensuring that appropriate exceptions are thrown in these situations. This suite emphasizes robust error handling and boundary condition testing.

`CalculatorRpnTest` evaluates Reverse Polish Notation (RPN) expressions. It utilizes a custom `evaluateRpn` method to calculate the result of an RPN string and compares it to the expected outcome using assertions. This test suite demonstrates the ability to handle different mathematical expression formats.


## Table of Contents
- [CalculatorBasicTest.md](CalculatorBasicTest.md)
  - **Description:** This file contains unit tests for basic arithmetic operations (addition, subtraction, multiplication, division) in a calculator implementation. It uses standard Java assertion methods to verify the correctness of these operations and handles potential floating-point precision errors. 
- [CalculatorEdgeCaseTest.md](CalculatorEdgeCaseTest.md)
  - **Description:** This file contains unit tests for edge cases and error handling within a calculator implementation. It focuses on scenarios like division by zero and calculating factorials for negative numbers, ensuring that appropriate exceptions are thrown in these situations. 
- [CalculatorRpnTest.md](CalculatorRpnTest.md)
  - **Description:** This file contains unit tests for evaluating Reverse Polish Notation (RPN) expressions. It uses a custom `evaluateRpn` method to calculate the result of an RPN string and compares it to the expected outcome using assertions. 



