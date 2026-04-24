![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates a simple use case of an `ApiClient` class for making API requests. It fetches data from the JSONPlaceholder API twice, showcasing how caching improves performance for subsequent requests to the same endpoint. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()` Function**:
     - **Description:** The entry point of the script. It initializes an `ApiClient` object, makes two API requests to retrieve data for a specific todo item, and prints the results.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:**
        1. Creates an instance of `ApiClient` with the base URL set to "https://jsonplaceholder.typicode.com", timeout set to 4 seconds, and retries set to 3.
        2. Calls `client.get("/todos/1")` twice: once for the first request and again for the second (which should utilize caching).
        3. Prints the results of both requests.

   - **`ApiClient` Class**: This class is assumed to be defined in a separate file named "api_client.py". Refer to its documentation for detailed information about its methods, parameters, and return values.


**5. Pseudo Code:**



```
// Main Function: main()
  1. Create an instance of ApiClient with the following parameters:
    - base_url: https://jsonplaceholder.typicode.com
    - timeout: 4 seconds
    - retries: 3
  2. Print "Pierwsze pobranie..." (First retrieval...)
  3. Call the get() method on the ApiClient instance with the endpoint "/todos/1" and store the result in variable `result_1`.
  4. Print the value of `result_1`.
  5. Print "\nDrugie pobranie (powinno u?y? cache)...\n" (Second retrieval (should use cache)...)
  6. Call the get() method on the ApiClient instance again with the endpoint "/todos/1" and store the result in variable `result_2`.
  7. Print the value of `result_2`.

```



**6. Dependencies and Libraries:**

- **`api_client`**: This code relies on a custom `ApiClient` class defined in a separate file named "api_client.py". 


   - **Equivalent Libraries in Other Languages:**
     -  The functionality of the `ApiClient` class can be achieved using various libraries in different programming languages:
        - **Java**: `OkHttp`, `Apache HttpClient`
        - **Python**: `urllib` (built-in)
        - **C++**: `libcurl`



**7. Assumptions and Considerations:**

- The code assumes that the "api_client.py" file is located in the same directory as "main.py". 
- It relies on the JSONPlaceholder API being accessible and functioning correctly.



