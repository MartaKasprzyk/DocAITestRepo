![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Example.java Documentation

**1. Overview:**

This Java program demonstrates user account validation using a separate `UserRegistrationValidator` class. It creates example user accounts, validates them against predefined rules, and prints the results to the console. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** Example.java

**4. Detailed Documentation:**

   - **`Example(String name)` Constructor:**
     - **Description:** Initializes an `Example` object with a given name and creates an instance of `UserRegistrationValidator`.
     - **Parameters:** 
        - `name`: The name of the example module (String).
     - **Return Values:** None.

   - **`getName()` Method:**
     - **Description:** Returns the name of the example module.
     - **Parameters:** None.
     - **Return Values:** The name of the example module as a String.

   - **`display()` Method:**
     - **Description:** Prints the name of the example module to the console.
     - **Parameters:** None.
     - **Return Values:** None.

   - **`validateUser(UserAccount user)` Method:**
     - **Description:** Validates a given `UserAccount` object using the associated `UserRegistrationValidator`.
     - **Parameters:** 
        - `user`: The `UserAccount` object to be validated (UserAccount).
     - **Return Values:** A `ValidationReport` object containing validation results.

   - **`runValidationDemo()` Method:**
     - **Description:** Creates two example user accounts, one valid and one invalid, and calls `validateUser` for each account. Prints the validation results to the console.
     - **Parameters:** None.
     - **Return Values:** None.

   - **`printResult(UserAccount user)` Method:**
     - **Description:** Validates a given `UserAccount`, retrieves the `ValidationReport`, and prints the validation status (OK or BLAD) along with any issues found to the console.
     - **Parameters:** 
        - `user`: The `UserAccount` object to be validated (UserAccount).
     - **Return Values:** None.

   - **`main(String[] args)` Method:**
     - **Description:** Entry point of the program. Creates an instance of `Example`, calls its `display()` and `runValidationDemo()` methods, demonstrating the validation process.
     - **Parameters:** 
        - `args`: Command line arguments (String array).
     - **Return Values:** None.

**5. Key Variables and Data Structures:**

   - **`name`**: A private final String variable storing the name of the example module.
   - **`validator`**: A private final instance of `UserRegistrationValidator`, responsible for validating user accounts.
   - **`UserAccount`**: A class (not shown in the provided code) representing a user account with attributes like username, email, password, and age.

**6. Dependencies:**

   - **`UserRegistrationValidator`**: This class is assumed to exist and implement validation logic for `UserAccount` objects. It's not included in the provided code snippet.
   - **`ValidationReport`**: A class (not shown) that likely holds information about the validation results, including whether the account is valid and any specific issues found.

**7. Assumptions:**

   - The `UserRegistrationValidator` class has a `validate(UserAccount)` method that returns a `ValidationReport`.
   - The `ValidationReport` class has methods like `isValid()` and `getIssues()` to access validation status and error messages.



**8. Pseudo Code:**


```
// Class: Example

// Constructor: Example(String name)
  1. Set the 'name' variable to the provided value.
  2. Create an instance of UserRegistrationValidator and store it in the 'validator' variable.

// Method: getName()
  1. Return the value stored in the 'name' variable.

// Method: display()
  1. Print "Example name: " followed by the value stored in the 'name' variable to the console.

// Method: validateUser(UserAccount user)
  1. Call the 'validate' method of the 'validator' object, passing the provided 'user' as an argument.
  2. Return the result of the validation call (a ValidationReport object).

// Method: runValidationDemo()
  1. Create a valid UserAccount instance named 'validUser'.
  2. Create an invalid UserAccount instance named 'invalidUser'.
  3. Call the 'printResult' method with 'validUser' as an argument.
  4. Call the 'printResult' method with 'invalidUser' as an argument.

// Method: printResult(UserAccount user)
  1. Call the 'validateUser' method, passing the provided 'user' as an argument.
  2. Print "Sprawdzanie uzytkownika: " followed by the username of the 'user'.
  3. If the returned ValidationReport is valid:
    - Print "Wynik: OK - dane sa poprawne."
  4. Else (if the ValidationReport is not valid):
    - Print "Wynik: BLAD - znaleziono problemy:"
    - Iterate through each issue in the 'getIssues' method of the ValidationReport:
      - Print "- " followed by the current issue.
  5. Print a blank line to separate results.

// Method: main(String[] args)
  1. Create an instance of Example, passing "UserValidationModule" as the name.
  2. Call the 'display' method on the created Example object.
  3. Call the 'runValidationDemo' method on the created Example object.



