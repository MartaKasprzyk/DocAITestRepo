![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory existence. 

**2. Package/Module Name:**  N/A (Bash script)

**3. Class/File Name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a message prefixed with the script's name and timestamp. Used for logging information during execution.
     - **Parameters:** 
       - `$1`: The message to be logged.
     - **Return Values:** None.
     - **Important Logic:** Uses `printf` to format the output string.

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files with a specific extension within the repository.
     - **Parameters:** 
       - `$1`: The file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the count of files with the specified extension.
     - **Important Logic:** Uses `find` to locate files matching the pattern "*.extension" and `wc -l` to count the lines (files) found.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory, printing "OK" or "MISS" accordingly.
     - **Parameters:** 
       - `$1`: The path to check.
       - `$2`: The type of entity expected ("file" or "dir").
     - **Return Values:** None.
     - **Important Logic:** Uses conditional statements (`[[ ]]`) to determine the path type and print the appropriate message.

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary file (`repository-summary.txt`) containing file counts by extension and checks for required directory existence.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:** 
       - Calls `count_files_by_extension()` to get file counts for various extensions.
       - Uses a block of commands (`{ ... } > "$SUMMARY_FILE"`) to write the summary information to the specified file.

   - **`print_help()` Function:**
     - **Description:** Prints usage instructions and available options for the script.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:** Uses `cat <<'EOF'` to print a multiline string containing help information.

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check and prints the results to the console.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:** Calls `check_path_exists()` for each required directory/file.

   - **`main()` Function:**
     - **Description:** Entry point of the script, handling command line arguments and calling appropriate functions.
     - **Parameters:** 
       - `$@`: All command line arguments passed to the script.
     - **Return Values:** None.
     - **Important Logic:** Uses a `case` statement to process different options:
       - "--summary": Calls `generate_summary()`.
       - "--check": Calls `run_check_to_console()`.
       - "--help" or "-h": Calls `print_help()`.
       - Empty argument: Calls `generate_summary()` by default.
       - Unknown option: Prints an error message and calls `print_help()`.



**5. Pseudo Code:**

```
// Main Script Execution

1.  Get command line arguments using "$@".
2.  Check for options:
    *   "--summary":
        *   Call "generate_summary()" function to create the summary file.
        *   Log a message indicating successful summary generation.
    *   "--check":
        *   Call "run_check_to_console()" function to check repository structure and print results to console.
    *   "--help" or "-h":
        *   Call "print_help()" function to display usage instructions.
    *   No option provided:
        *   Call "generate_summary()" function by default.
3.  Handle unknown options:
    *   Print an error message indicating the unrecognized option.
    *   Call "print_help()" function to display usage instructions.
    *   Exit with an error code (1).



```

**6. Dependencies and Libraries:**

- **Bash:** This script relies on the Bash shell interpreter for execution. 


