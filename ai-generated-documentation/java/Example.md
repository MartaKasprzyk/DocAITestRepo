![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Example.java Documentation

**1. Overview:**

This Java program demonstrates user account validation using a separate `UserRegistrationValidator` class. It creates example user accounts, validates them against predefined rules, and prints the validation results to the console. 

**2. Package/module name:** None (it's a standalone class)

**3. Class/file name:** Example.java

**4. Detailed Documentation:**

   - **`Example(String name)`:**
     - **Description:** Constructor for the `Example` class. Initializes the instance variable `name` with the provided value and creates an instance of `UserRegistrationValidator`.
     - **Parameters:** 
         - `name`: The name of the example module (String).
     - **Return Values:** None

   - **`getName()`:**
     - **Description:** Returns the name of the example module.
     - **Parameters:** None
     - **Return Values:** The name of the example module (String).

   - **`display()`:**
     - **Description:** Prints the name of the example module to the console.
     - **Parameters:** None
     - **Return Values:** None

   - **`validateUser(UserAccount user)`:**
     - **Description:** Validates a given `UserAccount` object using the `validator` instance and returns a `ValidationReport` containing the validation results.
     - **Parameters:** 
         - `user`: The `UserAccount` object to be validated (UserAccount).
     - **Return Values:** A `ValidationReport` object containing the validation status and any issues found (ValidationReport).

   - **`runValidationDemo()`:**
     - **Description:** Demonstrates user account validation by creating two example user accounts: one valid and one invalid. It then calls `validateUser` for each account and prints the validation results to the console.
     - **Parameters:** None
     - **Return Values:** None

   - **`printResult(UserAccount user)`:**
     - **Description:** Prints the validation result for a given `UserAccount`. If the validation is successful, it prints "OK - dane sa poprawne." Otherwise, it prints "BLAD - znaleziono problemy:" followed by a list of issues found.
     - **Parameters:** 
         - `user`: The `UserAccount` object to be validated (UserAccount).
     - **Return Values:** None

   - **`main(String[] args)`:**
     - **Description:** Entry point for the program. Creates an instance of `Example`, calls its `display()` and `runValidationDemo()` methods, and exits.
     - **Parameters:** 
         - `args`: Command line arguments (String array).
     - **Return Values:** None

**5. Key Variables and Data Structures:**

   - **`name`:** A private final String variable storing the name of the example module.
   - **`validator`:** A private final instance of `UserRegistrationValidator`, responsible for validating user accounts.
   - **`UserAccount`:** A class (not shown in the provided code) representing a user account with attributes like username, email, password, and age.

**6. Dependencies and Libraries:**

   - **UserRegistrationValidator:** This class is assumed to be defined elsewhere in the project and handles the validation logic based on predefined rules.
   - **ValidationReport:** A class (not shown) that encapsulates the validation results, including a boolean indicating validity and a list of issues found.



**7. Pseudo Code:**

```
// Class: Example

// Constructor: Example(String name)
  1. Set instance variable 'name' to the provided value.
  2. Create an instance of UserRegistrationValidator and store it in the 'validator' instance variable.

// Method: getName()
  1. Return the value stored in the 'name' instance variable.

// Method: display()
  1. Print "Example name: " followed by the value of the 'name' instance variable to the console.

// Method: validateUser(UserAccount user)
  1. Call the 'validate' method of the 'validator' instance, passing the provided 'user' object as an argument.
  2. Return the ValidationReport object returned by the validator.

// Method: runValidationDemo()
  1. Create a valid UserAccount object with sample data (e.g., "anna.kowalska", "anna.kowalska@example.com", "Haslo#2026", 28).
  2. Create an invalid UserAccount object with sample data that violates validation rules (e.g., "a", "zly-mail", "123", 14).
  3. Call 'printResult' for the valid user account.
  4. Call 'printResult' for the invalid user account.

// Method: printResult(UserAccount user)
  1. Call 'validateUser' with the provided 'user' object to obtain a ValidationReport.
  2. Print "Sprawdzanie uzytkownika: " followed by the username of the 'user' object.
  3. If the ValidationReport indicates success (isValid() returns true):
    - Print "Wynik: OK - dane sa poprawne."
  4. Otherwise:
    - Print "Wynik: BLAD - znaleziono problemy:"
    - Iterate through each issue in the ValidationReport's 'getIssues' list and print it to the console.

// Method: main(String[] args)
  1. Create an instance of Example with the name "UserValidationModule".
  2. Call 'display' on the created Example object.
  3. Call 'runValidationDemo' on the created Example object.



```


