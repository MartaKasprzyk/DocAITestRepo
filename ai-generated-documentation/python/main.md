![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates a simple use case of the `ApiClient` class to fetch data from a public API (JSONPlaceholder). It showcases how the `ApiClient` handles caching for repeated requests to the same endpoint, improving efficiency. 

**2. Package/module name:**  None (assuming this is a standalone script)

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()`:**
     - **Description:** The entry point of the script. It initializes an `ApiClient` instance, makes two API calls to retrieve data for "todos/1", and prints the results. 
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:**
       1. Creates an instance of `ApiClient` with:
          - `base_url`: https://jsonplaceholder.typicode.com
          - `timeout`: 4 seconds
          - `retries`: 3 attempts
       2. Calls `client.get("/todos/1")` twice, demonstrating the caching mechanism. The second call should retrieve data from the cache, resulting in faster execution and potentially different output (e.g., "from_cache": True).

   - **`if __name__ == "__main__":`:**
     - **Description:** This standard Python idiom ensures that `main()` is executed only when the script is run directly, not when it's imported as a module.


**5. Key Variables and Data Structures:**

*  `client`: An instance of the `ApiClient` class, responsible for making API requests.
*  `result_1`, `result_2`: Dictionaries containing the parsed JSON response data from the API calls.



**6. Dependencies and Libraries:**

* **api_client:** This is a custom module (presumably in the same directory) that provides the `ApiClient` class. 
* **requests:** The `ApiClient` likely relies on the `requests` library for making HTTP requests. Equivalent libraries in other languages include:
    * Java: OkHttp, Apache HttpClient
    * Python: `urllib` (built-in)
    * C++: libcurl

**7. Pseudo Code:**



```
// Script Execution

  1. Check if the script is being run directly (`if __name__ == "__main__":`)
     - If yes, proceed to execute the main function.

// Function: main()

  1. Create an instance of ApiClient named 'client' with:
     - base_url: https://jsonplaceholder.typicode.com
     - timeout: 4 seconds
     - retries: 3 attempts

  2. Print "Pierwsze pobranie..." (First retrieval...)

  3. Call client.get("/todos/1") and store the result in 'result_1'
  4. Print 'result_1'

  5. Print "\nDrugie pobranie (powinno u?y? cache)...\n" (Second retrieval (should use cache)...)

  6. Call client.get("/todos/1") again and store the result in 'result_2'
  7. Print 'result_2'



```




