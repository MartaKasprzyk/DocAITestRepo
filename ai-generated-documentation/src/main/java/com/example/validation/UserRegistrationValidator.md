![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## UserRegistrationValidator.java Documentation

**1. Overview:**

This Java code defines a `UserRegistrationValidator` class responsible for validating user registration data. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation. The validator checks the username, email address, password, and age against predefined rules and formats. 

**2. Package/module name:** com.example.validation

**3. Class/file name:** UserRegistrationValidator.java

**4. Detailed Documentation:**

   - **`validate(UserAccount user)` Method**:
     - **Description:** Validates the provided `UserAccount` object and returns a `ValidationReport` containing any validation errors.
     - **Parameters:**
        - `user`: (UserAccount) The `UserAccount` object to be validated.
     - **Return Values:** (ValidationReport) A `ValidationReport` object containing any validation issues found.

     - **Important Logic:**
       1. Checks if the `user` object is null. If so, adds an error message and returns the report immediately.
       2. Calls individual validation methods for username, email, password, and age.
       3. Returns the populated `ValidationReport` object.

   - **`validateUsername(String username, ValidationReport report)` Method**:
     - **Description:** Validates the provided username against predefined rules.
     - **Parameters:**
        - `username`: (str) The username to be validated.
        - `report`: (ValidationReport) The `ValidationReport` object to store any validation issues.
     - **Return Values:** None.

     - **Important Logic:**
       1. Checks if the username is null or blank. If so, adds an error message and returns.
       2. Checks if the username length is between 3 and 20 characters. Adds an error message if not.
       3. Checks if the username contains only alphanumeric characters, periods, underscores, and hyphens. Adds an error message if not.

   - **`validateEmail(String email, ValidationReport report)` Method**:
     - **Description:** Validates the provided email address against a regular expression.
     - **Parameters:**
        - `email`: (str) The email address to be validated.
        - `report`: (ValidationReport) The `ValidationReport` object to store any validation issues.
     - **Return Values:** None.

     - **Important Logic:**
       1. Checks if the email is null or blank. If so, adds an error message and returns.
       2. Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format. Adds an error message if not valid.

   - **`validatePassword(String password, ValidationReport report)` Method**:
     - **Description:** Validates the provided password against several criteria.
     - **Parameters:**
        - `password`: (str) The password to be validated.
        - `report`: (ValidationReport) The `ValidationReport` object to store any validation issues.
     - **Return Values:** None.

     - **Important Logic:**
       1. Checks if the password is null or blank. If so, adds an error message and returns.
       2. Checks if the password length is at least 8 characters. Adds an error message if not.
       3. Checks if the password contains at least one uppercase letter, lowercase letter, digit, and special character. Adds an error message for each missing criteria.

   - **`validateAge(int age, ValidationReport report)` Method**:
     - **Description:** Validates the provided age against a reasonable range.
     - **Parameters:**
        - `age`: (int) The age to be validated.
        - `report`: (ValidationReport) The `ValidationReport` object to store any validation issues.
     - **Return Values:** None.

     - **Important Logic:**
       1. Checks if the age is less than 18. Adds an error message if so.
       2. Checks if the age is greater than 120. Adds an error message if so.



**5. Key Variables and Data Structures:**

   - `ValidationReport`: A custom data structure (not shown in the code) likely used to store validation errors and messages.


**6. Dependencies and Libraries:**

   - The code relies on Java's built-in string manipulation and regular expression libraries.
   - Equivalent libraries in other languages:
      - **Python:** `re` module for regular expressions, `str` data type for strings.
      - **C++:** `<regex>` header for regular expressions, `std::string` data type for strings.

**7. Assumptions and Considerations:**

   - The code assumes the existence of a `ValidationReport` class with appropriate methods to add issues and store messages.



**8. Pseudo Code:**


```
// Class: UserRegistrationValidator

  1. **Method (validate(UserAccount user))**:
    - Check if the input `user` object is null.
      - If true, create a new `ValidationReport` object and add an error message "Obiekt uzytkownika jest pusty." to it.
      - Return the `ValidationReport` object.
    - Create a new `ValidationReport` object.
    - Call the `validateUsername`, `validateEmail`, `validatePassword`, and `validateAge` methods, passing the corresponding user attributes and the `ValidationReport` object as arguments.
    - Return the populated `ValidationReport` object.

  2. **Method (validateUsername(String username, ValidationReport report))**:
    - Check if the `username` is null or blank.
      - If true, add an error message "Nazwa uzytkownika jest wymagana." to the `report` object.
      - Return.
    - Check if the length of the `username` is between 3 and 20 characters.
      - If not, add an error message "Nazwa uzytkownika musi miec od 3 do 20 znakow." to the `report` object.
    - Check if the `username` contains only alphanumeric characters, periods, underscores, and hyphens.
      - If not, add an error message "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -" to the `report` object.

  3. **Method (validateEmail(String email, ValidationReport report))**:
    - Check if the `email` is null or blank.
      - If true, add an error message "Adres e-mail jest wymagany." to the `report` object.
      - Return.
    - Use a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the format of the `email`.
      - If not valid, add an error message "Adres e-mail ma niepoprawny format." to the `report` object.

  4. **Method (validatePassword(String password, ValidationReport report))**:
    - Check if the `password` is null or blank.
      - If true, add an error message "Haslo jest wymagane." to the `report` object.
      - Return.
    - Check if the length of the `password` is at least 8 characters.
      - If not, add an error message "Haslo musi miec co najmniej 8 znakow." to the `report` object.
    - Check if the `password` contains at least one uppercase letter, lowercase letter, digit, and special character.
      - If any of these criteria are missing, add corresponding error messages to the `report` object.

  5. **Method (validateAge(int age, ValidationReport report))**:
    - Check if the `age` is less than 18.
      - If true, add an error message "Uzytkownik musi miec co najmniej 18 lat." to the `report` object.
    - Check if the `age` is greater than 120.
      - If true, add an error message "Wiek uzytkownika jest poza realistycznym zakresem." to the `report` object.



```




