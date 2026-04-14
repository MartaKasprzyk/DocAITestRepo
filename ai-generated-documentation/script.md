![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory and file existence. 

**2. Package/module name:**  N/A (Bash scripts are not typically organized into packages)

**3. Class/file name:** script.sh

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a message prefixed with the script's name and timestamp to the console. Used for logging information during script execution.
     - **Parameters:** 
       - `$1`: A string representing the log message.
     - **Return Values:** None

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files with a specific extension within the repository.
     - **Parameters:**
       - `$1`: The file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the count of files with the specified extension.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory, printing "OK" or "MISS" accordingly.
     - **Parameters:**
       - `$1`: The path to check.
       - `$2`: The type of entity to check (file|dir).
     - **Return Values:** None

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary file (`repository-summary.txt`) containing file counts by extension and checks for required directory/file existence.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** 
       - Counts files with various extensions using `count_files_by_extension()`.
       - Prints the summary to the `SUMMARY_FILE` including timestamps, root path, file counts, and structure check results.

   - **`print_help()` Function:**
     - **Description:** Prints a help message describing script usage and options.
     - **Parameters:** None
     - **Return Values:** None

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check, printing results to the console.
     - **Parameters:** None
     - **Return Values:** None

   - **`main()` Function:**
     - **Description:** The main function that handles script execution based on provided arguments.
     - **Parameters:** 
       - `$@`: All command-line arguments passed to the script.
     - **Return Values:** None
     - **Important Logic:**
       - Parses command-line arguments using a `case` statement.
       - Calls appropriate functions based on the argument: `generate_summary`, `run_check_to_console`, or `print_help`.

**5. Pseudo Code:**


```
// Main Script Execution

1.  Set environment variables and error handling options.
2.  Define script name, repository root path, and summary file path.
3.  Define functions:
    - log(): Prints a message prefixed with the script's name to the console.
    - count_files_by_extension(): Counts files by extension using 'find' and 'wc'.
    - check_path_exists(): Checks if a path exists and is either a file or directory, printing "OK" or "MISS".
    - generate_summary(): Generates a summary file with file counts and structure checks.
    - print_help(): Prints help message for script usage.
    - run_check_to_console(): Performs structure check and prints results to console.
4.  Define main function:
    - Parse command-line arguments using a case statement.
      - If "--summary" is provided, call generate_summary().
      - If "--check" is provided, call run_check_to_console().
      - If "--help" or "-h" is provided, call print_help().
      - Otherwise (no arguments), call generate_summary().
    - Handle unknown options by printing an error message and help.

5.  Execute the main function with provided arguments.



```


**6. Dependencies and Libraries:**

* **Bash:** This script relies on the Bash shell interpreter for execution. 
* **`find` Command:** Used to locate files within the repository based on patterns.
* **`wc` Command:** Used to count lines in output from `find`.
* **`tr` Command:** Used to remove spaces from the output of `wc`.



