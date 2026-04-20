![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) is designed to analyze a software repository's structure and generate a summary report of its contents. It counts files based on their extensions, checks for the existence of specific required directories and files, and outputs both the summary and structure check results to a text file (`repository-summary.txt`).

**2. Package/module name:** N/A (Bash script)

**3. Class/file name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a message prefixed with the script's name and timestamp to the console. Used for logging information during script execution.
     - **Parameters:** 
        - `$1`: The message to be logged.
     - **Return Values:** None

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files within the repository that have a specific file extension.
     - **Parameters:**
        - `$1`: The file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the number of files with the specified extension.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory, depending on the `$2` parameter. Prints "OK" if it exists as expected, otherwise prints "MISS".
     - **Parameters:**
        - `$1`: The path to be checked.
        - `$2`: The type of entity to check (file|dir).
     - **Return Values:** None

   - **`generate_summary()` Function:**
     - **Description:** Generates a summary report of the repository's contents, including file counts by extension and a structure check for required directories and files. Writes the summary to `repository-summary.txt`.
     - **Parameters:** None
     - **Return Values:** None

   - **`print_help()` Function:**
     - **Description:** Prints a help message to the console, outlining the script's usage options.
     - **Parameters:** None
     - **Return Values:** None

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the structure check for required directories and files, printing the results to the console.
     - **Parameters:** None
     - **Return Values:** None

   - **`main()` Function:**
     - **Description:** The main entry point of the script. Parses command-line arguments and calls appropriate functions based on user input.
     - **Parameters:** 
        - `$@`: All command-line arguments passed to the script.
     - **Return Values:** None

**5. Dependencies and Libraries:**

- This script relies on standard Bash shell features and does not explicitly depend on external libraries.


**6. Pseudo Code:**



```
// Script Execution: script.sh

1.  Initialize variables:
    -   `SCRIPT_NAME`: Set to the name of the script (`script.sh`).
    -   `REPO_ROOT`: Determine the root directory of the repository using `cd "$(dirname "$0")" && pwd"`.
    -   `SUMMARY_FILE`: Set to the path for the summary file (`repository-summary.txt`).

2.  Process command-line arguments:
    -   If no arguments are provided, call `generate_summary()` and print a success message.
    -   If "--summary" is provided, call `generate_summary()`.
    -   If "--check" is provided, call `run_check_to_console()`.
    -   If "--help" or "-h" is provided, call `print_help()` and exit.
    -   For any other unrecognized option, print an error message and call `print_help()`.

3.  `generate_summary()` Function:
    -   Log a start message for summary generation.
    -   Count files by extension using `count_files_by_extension()`:
        -   Java (.java)
        -   Python (.py)
        -   JavaScript (.js)
        -   XML (.xml)
        -   Properties (.properties)
        -   Shell scripts (.sh)
    -   Check the existence of required files and directories using `check_path_exists()`:
        -   `pom.xml` (file)
        -   `config.properties` (file)
        -   `config.xml` (file)
        -   `java` directory
        -   `python` directory
        -   `javascript` directory
        -   `empty_folder` directory
    -   Write the summary to `repository-summary.txt`:
        -   Include timestamp, repository root path, file counts by extension, and structure check results.

4.  `run_check_to_console()` Function:
    -   Log a start message for structure check.
    -   Perform structure checks using `check_path_exists()`.
    -   Print the results to the console (OK or MISS).



```




