![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Example.java Documentation

**1. Overview:**

This Java program demonstrates user account validation using a separate `UserRegistrationValidator` class. It creates example user accounts, validates them against predefined rules, and prints the validation results to the console. 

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
     - **Return Values:**  The name of the example module (String).

   - **`display()` Method:**
     - **Description:** Prints the name of the example module to the console.
     - **Parameters:** None.
     - **Return Values:** None.

   - **`validateUser(UserAccount user)` Method:**
     - **Description:** Validates a given `UserAccount` object using the associated `UserRegistrationValidator`.
     - **Parameters:** 
        - `user`: The `UserAccount` object to be validated (UserAccount).
     - **Return Values:** A `ValidationReport` object containing the validation results (ValidationReport).

   - **`runValidationDemo()` Method:**
     - **Description:** Creates two example user accounts, one valid and one invalid, and calls `printResult` for each to demonstrate the validation process.
     - **Parameters:** None.
     - **Return Values:** None.

   - **`printResult(UserAccount user)` Method:**
     - **Description:** Validates a given `UserAccount`, prints the username being checked, and displays the validation result (OK or BLAD with specific issues) based on the returned `ValidationReport`.
     - **Parameters:** 
        - `user`: The `UserAccount` object to be validated (UserAccount).
     - **Return Values:** None.

   - **`main(String[] args)` Method:**
     - **Description:** Entry point of the program. Creates an instance of `Example`, displays its name, and runs the validation demo.
     - **Parameters:** 
        - `args`: Command line arguments (String array).
     - **Return Values:** None.

**5. Key Variables and Data Structures:**

   - **`name`:** A private final String variable storing the name of the example module.
   - **`validator`:** A private final instance of `UserRegistrationValidator`, responsible for validating user accounts.
   - **`UserAccount`:** A class (not shown in provided code) representing a user account with properties like username, email, password, and age.

**6. Dependencies and Libraries:**

   - **UserRegistrationValidator:** This class is assumed to be defined elsewhere in the project and provides validation logic for `UserAccount` objects.
   - **java.lang.String:** Used for string manipulation and data representation.
   - **System.out.println():** Standard output stream used for printing results to the console.

**7. Assumptions:**

   - The `UserRegistrationValidator` class is available and implements the necessary validation rules.
   - The `UserAccount` class has properties like username, email, password, and age.


**8. Pseudo Code:**



```
// Class: Example

// Constructor: Example(String name)
  1. Set the 'name' variable to the provided value.
  2. Create a new instance of UserRegistrationValidator and store it in the 'validator' variable.

// Method: getName()
  1. Return the value stored in the 'name' variable.

// Method: display()
  1. Print "Example name: " followed by the value stored in the 'name' variable to the console.

// Method: validateUser(UserAccount user)
  1. Call the 'validate' method of the 'validator' object, passing the provided 'user' as an argument.
  2. Return the ValidationReport object returned by the validator.

// Method: runValidationDemo()
  1. Create a valid UserAccount object with valid data (e.g., "anna.kowalska", "anna.kowalska@example.com", "Haslo#2026", 28).
  2. Create an invalid UserAccount object with invalid data (e.g., "a", "zly-mail", "123", 14).
  3. Call the 'printResult' method for the valid user account.
  4. Call the 'printResult' method for the invalid user account.

// Method: printResult(UserAccount user)
  1. Validate the provided 'user' using the 'validateUser' method.
  2. Print "Sprawdzanie uzytkownika: " followed by the username of the 'user'.
  3. If the ValidationReport indicates a valid account:
    - Print "Wynik: OK - dane sa poprawne."
  4. Otherwise (if the ValidationReport indicates invalid data):
    - Print "Wynik: BLAD - znaleziono problemy:"
    - Iterate through each issue in the ValidationReport's 'issues' list and print it on a separate line.

// Method: main(String[] args)
  1. Create a new instance of Example with the name "UserValidationModule".
  2. Call the 'display' method to print the example module name.
  3. Call the 'runValidationDemo' method to perform the validation demonstration.



```

