![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Example.java Documentation

**1. Overview:**

This Java code demonstrates user account validation using a separate `UserRegistrationValidator` class. The `Example` class creates instances of `UserAccount`, validates them against predefined rules, and prints the validation results. It showcases basic object-oriented programming concepts like encapsulation, dependency injection, and error handling.

**2. Package/module name:** com.example.validation

**3. Class/file name:** Example.java

**4. Detailed Documentation:**

   - **`Example(String name)`:**
     - **Description:** Constructor for the `Example` class. Initializes the instance variable `name` with the provided value and creates a new `UserRegistrationValidator` object.
     - **Parameters:** 
         - `name`: The name of the example module (String).
     - **Return Values:** None.

   - **`getName()`:**
     - **Description:** Returns the name of the example module.
     - **Parameters:** None.
     - **Return Values:** The name of the example module as a String.

   - **`display()`:**
     - **Description:** Prints the name of the example module to the console.
     - **Parameters:** None.
     - **Return Values:** None.

   - **`validateUser(UserAccount user)`:**
     - **Description:** Validates a given `UserAccount` object using the `validator` instance and returns a `ValidationReport` containing the validation results.
     - **Parameters:** 
         - `user`: The `UserAccount` object to be validated (UserAccount).
     - **Return Values:** A `ValidationReport` object representing the validation outcome (ValidationReport).

   - **`runValidationDemo()`:**
     - **Description:** Demonstrates user account validation by creating two sample `UserAccount` objects: one valid and one invalid. It then calls `validateUser` for each object and prints the validation results using `printResult`.
     - **Parameters:** None.
     - **Return Values:** None.

   - **`printResult(UserAccount user)`:**
     - **Description:** Prints the validation result for a given `UserAccount` object to the console. It calls `validateUser` to obtain the validation report and displays either "OK - dane sa poprawne." (OK - data are correct) or "BLAD - znaleziono problemy:" (ERROR - problems found) along with specific issues if any.
     - **Parameters:** 
         - `user`: The `UserAccount` object for which to print the validation result (UserAccount).
     - **Return Values:** None.

   - **`main(String[] args)`:**
     - **Description:** Entry point of the program. Creates an instance of `Example`, calls its `display` and `runValidationDemo` methods, demonstrating the functionality.
     - **Parameters:** 
         - `args`: Command line arguments (String array).
     - **Return Values:** None.

**5. Key Variables and Data Structures:**

   - **`name`:** A private final String variable storing the name of the example module.
   - **`validator`:** A private instance of `UserRegistrationValidator`, responsible for validating user account data.
   - **`UserAccount`:** A class (not fully defined in the provided code) representing a user account with attributes like username, email, password, and age.

**6. Dependencies and Libraries:**

   - **UserRegistrationValidator:** This class is assumed to exist and implement validation logic based on predefined rules for `UserAccount` objects. It's not part of standard Java libraries and would need to be implemented separately.
   - **ValidationReport:** Another custom class (not fully defined) that likely holds the validation results, including a boolean flag indicating validity and a list of error messages.

**7. Assumptions and Constraints:**

   - The `UserRegistrationValidator` and `ValidationReport` classes are assumed to be available and implemented correctly.
   - The code assumes valid input for user account data. No explicit input validation is performed beyond the `UserRegistrationValidator`.



**8. Pseudo Code:**


```
// Class: Example

// Constructor: Example(String name)
  1. Set instance variable 'name' to the provided value.
  2. Create a new instance of UserRegistrationValidator and assign it to the 'validator' instance variable.

// Method: getName()
  1. Return the value stored in the 'name' instance variable.

// Method: display()
  1. Print "Example name: " followed by the value of the 'name' instance variable to the console.

// Method: validateUser(UserAccount user)
  1. Call the 'validate' method of the 'validator' instance, passing the provided 'user' object as an argument.
  2. Return the ValidationReport object returned by the validator.

// Method: runValidationDemo()
  1. Create a valid UserAccount object named 'validUser'.
  2. Create an invalid UserAccount object named 'invalidUser'.
  3. Call printResult('validUser') to display validation results for the valid user.
  4. Call printResult('invalidUser') to display validation results for the invalid user.

// Method: printResult(UserAccount user)
  1. Call validateUser(user) to obtain the ValidationReport for the provided 'user' object.
  2. Print "Sprawdzanie uzytkownika: " followed by the value of the 'user'.getUsername() method.
  3. If the report indicates validity (isValid() returns true):
     - Print "Wynik: OK - dane sa poprawne." (OK - data are correct).
  4. Otherwise (report is invalid):
     - Print "Wynik: BLAD - znaleziono problemy:" (ERROR - problems found).
     - Iterate through each issue in the report's 'getIssues()' list and print it to the console.

// Method: main(String[] args)
  1. Create a new instance of Example, passing "UserValidationModule" as the name.
  2. Call display() on the created Example object.
  3. Call runValidationDemo() on the created Example object.



```




