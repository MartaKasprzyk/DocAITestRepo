![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory existence. 

**2. Package/Module Name:**  N/A (Bash Script)

**3. Class/File Name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a log message prefixed with the script's name and timestamp.
     - **Parameters:** 
       - `$1`: The message to be logged.
     - **Return Values:** None
     - **Important Logic:** Uses `printf` for formatted output, ensuring consistent logging structure.

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files with a specific extension within the repository.
     - **Parameters:** 
       - `$1`: The file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the file count.
     - **Important Logic:** Uses `find` to locate files matching the extension and `wc -l` to count them, removing spaces from the output using `tr -d ' '`.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists as either a file or directory.
     - **Parameters:** 
       - `$1`: The path to check.
       - `$2`: The type of entity to check (file|dir).
     - **Return Values:** None
     - **Important Logic:** Uses conditional statements (`[[ ]]`) to determine the path type and prints "OK" if it exists or "MISS" if not.

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary report including file counts by extension and required structure checks.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `count_files_by_extension()` for each supported extension, then constructs the summary report string with timestamps, root directory, file counts, and structure check results. Writes the summary to `repository-summary.txt`.

   - **`print_help()` Function:**
     - **Description:** Prints a help message describing script usage and options.
     - **Parameters:** None
     - **Return Values:** None

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check and prints results to the console.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `check_path_exists()` for each required directory/file, printing "OK" or "MISS" based on existence.

   - **`main()` Function:**
     - **Description:** Entry point of the script, parses command line arguments and calls appropriate functions.
     - **Parameters:** 
       - `$@`: All command line arguments passed to the script.
     - **Return Values:** None
     - **Important Logic:** Uses a `case` statement to handle different options: "--summary", "--check", "--help", or no argument (default behavior). Calls corresponding functions based on the chosen option.

**5. Dependencies and Libraries:**

* Bash Shell: This script relies on the Bash shell interpreter for execution.


**6. Pseudo Code:**



```
// Main Script Execution

1.  Get command line arguments using "$@".
2.  Check if any options are provided:
    -   If "--summary" is provided:
        -   Call `generate_summary()` function to create the summary report.
        -   Log a message indicating successful summary generation and file location.
    -   If "--check" is provided:
        -   Call `run_check_to_console()` function to perform structure checks and print results to console.
    -   If "--help" or "-h" is provided:
        -   Call `print_help()` function to display usage instructions.
    -   If no options are provided (default behavior):
        -   Call `generate_summary()` function to create the summary report.
        -   Log a message indicating successful summary generation and file location.

3.  Handle unknown options:
    -   Print an error message indicating the unrecognized option.
    -   Display help message using `print_help()`.
    -   Exit with an error code (1).



```




