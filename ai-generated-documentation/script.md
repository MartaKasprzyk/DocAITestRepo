![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory and file existence. 

The script offers three main functionalities:

- **Generate Summary Report:** Counts files based on their extensions (e.g., `.java`, `.py`, `.js`) and writes the results to `repository-summary.txt`.
- **Check Required Structure:** Verifies the presence of specific directories and files (`pom.xml`, `config.properties`, etc.) within the repository.
- **Print Help Message:** Displays usage instructions when invoked with the `--help` option.

**2. Package/Module Name:**  N/A (Bash script)

**3. Class/File Name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a log message prefixed with the script's name and timestamp.
     - **Parameters:** 
       - `$1`: The message to be logged.
     - **Return Values:** None
     - **Important Logic:** Uses `printf` to format the output string.

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts files with a specific extension within the repository.
     - **Parameters:** 
       - `$1`: The file extension (e.g., "java").
     - **Return Values:** An integer representing the number of files found.
     - **Important Logic:** Uses `find` to locate files matching the pattern, pipes the output to `wc -l` for counting lines, and uses `tr -d ' '` to remove whitespace from the count.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists as either a file or directory and prints a "OK" or "MISS" status.
     - **Parameters:** 
       - `$1`: The path to check.
       - `$2`: The type of entity ("file" or "dir").
     - **Return Values:** None
     - **Important Logic:** Uses conditional statements (`[[ ... ]]`) to determine the path type and print the appropriate status message.

   - **`generate_summary()` Function:**
     - **Description:** Generates a summary report of file counts by extension and checks for required directory/file existence.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `count_files_by_extension()` to get file counts, then writes the results to `repository-summary.txt` along with a timestamp and repository root path. It also calls `check_path_exists()` for each required directory/file.

   - **`print_help()` Function:**
     - **Description:** Prints usage instructions for the script.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Uses `cat <<'EOF'` to print a multiline string containing usage information.

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check and prints the results to the console.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `check_path_exists()` for each required directory/file and prints the "OK" or "MISS" status.

   - **`main()` Function:**
     - **Description:** The main entry point of the script, handling command-line arguments and invoking appropriate functions.
     - **Parameters:** 
       - `$@`: All command-line arguments passed to the script.
     - **Return Values:** None
     - **Important Logic:** Uses a `case` statement to process command-line options (`--summary`, `--check`, `--help`) and calls the corresponding functions. If no option is provided, it generates the summary report by default.

**5. Pseudo Code:**


```
// Main Script Execution

1.  Get script arguments using "$@".
2.  Check for command-line options:
    -   If "--summary":
        -   Call `generate_summary()` function to create the repository summary file.
        -   Print a success message indicating the summary file location.
    -   If "--check":
        -   Call `run_check_to_console()` function to check required structure and print results to console.
    -   If "--help":
        -   Call `print_help()` function to display usage instructions.
    -   If no option provided:
        -   Call `generate_summary()` function by default.
        -   Print a success message indicating the summary file location.
3.  Handle unknown options:
    -   Print an error message indicating the unknown option.
    -   Display usage instructions using `print_help()`.
    -   Exit with an error code (1).



```

**6. Edge Cases and Error Handling:**

- **Missing Dependencies:** The script relies on Bash built-in commands (`find`, `wc`, `printf`, etc.). If these are not available, the script will fail.
- **Invalid Input:** 
    -  If a user provides an invalid option or argument, the script will print an error message and display usage instructions.

**7. Assumptions and Dependencies:**

- **Bash Environment:** The script assumes it is running in a Bash environment with access to standard utilities like `find`, `wc`, and `printf`.
- **Repository Structure:** The script assumes a specific repository structure with directories like `java`, `python`, `javascript`, etc., and files like `pom.xml`, `config.properties`, etc.



**8. Dependencies and Libraries:**

- **Bash:** This script directly uses Bash shell features and commands. There are no external libraries involved.
- **Equivalent Libraries in Other Languages:** 
    -  Python: You could achieve similar functionality using Python's `os` module for file system operations, `subprocess` module to execute shell commands, and `argparse` module for handling command-line arguments.



