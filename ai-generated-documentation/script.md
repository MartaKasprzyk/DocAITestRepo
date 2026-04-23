![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory and file presence. 

**2. Package/Module Name:**  N/A (Bash scripts are not typically organized into packages or modules)

**3. Class/File Name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a message prefixed with the script's name and timestamp to the console.
     - **Parameters:** 
       - `$1`: The message to be logged.
     - **Return Values:** None
     - **Important Logic:** Uses `printf` for formatted output, ensuring consistent logging format.

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files with a specific extension within the repository.
     - **Parameters:** 
       - `$1`: The file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the count of files with the specified extension.
     - **Important Logic:** Uses `find` to locate files matching the pattern, pipes the output to `wc -l` for counting lines (files), and uses `tr -d ' '` to remove whitespace from the output.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory. Prints "OK" if it exists, "MISS" otherwise.
     - **Parameters:** 
       - `$1`: The path to check.
       - `$2`: The type of entity to check (file|dir).
     - **Return Values:** None
     - **Important Logic:** Uses conditional statements (`[[ ]]`) to determine the existence and type of the path based on the provided arguments.

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary report including file counts by extension and checks for required directory/file presence.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `count_files_by_extension()` to get file counts, then constructs the summary report string containing timestamps, root path, file counts, and structure check results. Writes the summary to `repository-summary.txt`.

   - **`print_help()` Function:**
     - **Description:** Prints a help message with usage instructions and available options.
     - **Parameters:** None
     - **Return Values:** None

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check and prints the results to the console.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `check_path_exists()` for each required directory/file, printing "OK" or "MISS" based on the result.

   - **`main()` Function:**
     - **Description:** Entry point of the script. Parses command-line arguments and calls appropriate functions accordingly.
     - **Parameters:** 
       - `$@`: All command-line arguments passed to the script.
     - **Return Values:** None
     - **Important Logic:** Uses a `case` statement to handle different options: "--summary", "--check", "--help", or no argument (default behavior). Calls the corresponding functions based on the selected option and prints appropriate messages.

**5. Dependencies and Libraries:**

* **Bash:** This script relies heavily on Bash shell features like command substitution, conditional statements, loops, and variable manipulation.
* **Core Utilities:** It utilizes standard Unix utilities like `find`, `wc`, `printf`, and `echo`.


**6. Pseudo Code:**



```
// Main Script Execution

1.  Get the script name: SCRIPT_NAME = basename($0)
2.  Determine the repository root directory: REPO_ROOT = $(cd "$(dirname "$0")" && pwd)
3.  Set summary file path: SUMMARY_FILE = "$REPO_ROOT/repository-summary.txt"

4. **Process Command Line Arguments:**
    * If "--summary" is provided:
        * Call `generate_summary()` function to create the repository summary report and write it to `SUMMARY_FILE`.
        * Log a message indicating successful summary generation.
    * If "--check" is provided:
        * Call `run_check_to_console()` function to perform structure check and print results to console.
    * If "--help" or "-h" is provided:
        * Call `print_help()` function to display usage instructions.
    * Otherwise (no arguments):
        * Call `generate_summary()` function to create the repository summary report and write it to `SUMMARY_FILE`.
        * Log a message indicating successful summary generation.

5. Exit script



```




