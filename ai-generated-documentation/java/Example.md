![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Documentation for Example.java

**1. Overview:**

This Java program demonstrates user account validation using a separate `UserRegistrationValidator` class. It creates example user accounts, validates them against predefined rules, and prints the validation results to the console. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** Example.java

**4. Detailed Documentation:**

* **`Example(String name)`:**
    - **Description:** Constructor for the `Example` class. Initializes the instance variable `name` with the provided value and creates a new instance of `UserRegistrationValidator`.
    - **Parameters:** 
        - `name`: The name of the example module (String).
    - **Return Values:** None.

* **`getName()`:**
    - **Description:** Returns the name of the example module.
    - **Parameters:** None.
    - **Return Values:** The name of the example module (String).

* **`display()`:**
    - **Description:** Prints the name of the example module to the console.
    - **Parameters:** None.
    - **Return Values:** None.

* **`validateUser(UserAccount user)`:**
    - **Description:** Validates a given `UserAccount` object using the `validator` instance and returns a `ValidationReport` containing the validation results.
    - **Parameters:** 
        - `user`: The `UserAccount` object to be validated (UserAccount).
    - **Return Values:** A `ValidationReport` object representing the validation outcome (ValidationReport).

* **`runValidationDemo()`:**
    - **Description:** Demonstrates user account validation by creating two example user accounts: one valid and one invalid. It then calls `validateUser` for each account and prints the validation results to the console.
    - **Parameters:** None.
    - **Return Values:** None.

* **`printResult(UserAccount user)`:**
    - **Description:** Prints the validation result for a given `UserAccount`. If the validation is successful, it displays "OK - dane sa poprawne." Otherwise, it lists all identified issues.
    - **Parameters:** 
        - `user`: The `UserAccount` object to be validated (UserAccount).
    - **Return Values:** None.

* **`main(String[] args)`:**
    - **Description:** Entry point of the program. Creates an instance of `Example`, displays its name, and then calls `runValidationDemo` to perform user account validation demonstrations.
    - **Parameters:** 
        - `args`: Command line arguments (String array).
    - **Return Values:** None.

**5. Key Variables and Data Structures:**

* **`name`:** A private final String variable storing the name of the example module.
* **`validator`:** A private instance of `UserRegistrationValidator`, responsible for validating user accounts.
* **`UserAccount`:** A class (not shown in the provided code) representing a user account with attributes like username, email, password, and age.
* **`ValidationReport`:** A class (not shown in the provided code) containing information about the validation results, including whether it's valid and a list of issues found.

**6. Dependencies and Libraries:**

* **UserRegistrationValidator:** This class is assumed to be defined elsewhere in the project and handles user account validation logic.
* **UserAccount:** This class is also assumed to be defined elsewhere and represents the structure of a user account object.
* **ValidationReport:** Similar to `UserRegistrationValidator` and `UserAccount`, this class is assumed to be defined elsewhere and provides information about the validation results.

**7. Assumptions:**

* The code assumes that the `UserRegistrationValidator`, `UserAccount`, and `ValidationReport` classes are available and properly implemented within the project.
* It also assumes that the user account validation rules are defined within the `UserRegistrationValidator` class.



**8. Pseudo Code:**


```
// Class: Example

// Constructor: Example(name)
  1. Set instance variable 'name' to the provided value.
  2. Create a new instance of UserRegistrationValidator and assign it to the 'validator' instance variable.

// Method: getName()
  1. Return the value stored in the 'name' instance variable.

// Method: display()
  1. Print "Example name: " followed by the value of the 'name' instance variable to the console.

// Method: validateUser(user)
  1. Call the 'validate' method of the 'validator' instance, passing the provided 'user' object as an argument.
  2. Return the result of the validation call (a ValidationReport object).

// Method: runValidationDemo()
  1. Create a valid user account ('validUser') with sample data.
  2. Create an invalid user account ('invalidUser') with sample data.
  3. Call 'printResult' for 'validUser'.
  4. Call 'printResult' for 'invalidUser'.

// Method: printResult(user)
  1. Call 'validateUser' on the provided 'user' object to obtain a ValidationReport.
  2. Print "Sprawdzanie uzytkownika: " followed by the username of the 'user' object.
  3. If the ValidationReport indicates success (isValid() returns true):
    - Print "Wynik: OK - dane sa poprawne."
  4. Otherwise:
    - Print "Wynik: BLAD - znaleziono problemy:"
    - Iterate through each issue in the ValidationReport's 'getIssues' list and print it on a separate line.

// Method: main(args)
  1. Create a new instance of Example, passing "UserValidationModule" as the name.
  2. Call 'display' on the created Example object.
  3. Call 'runValidationDemo' on the created Example object.



```




