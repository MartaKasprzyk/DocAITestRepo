![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Documentation for main.py

**1. Overview:**

This Python script demonstrates the usage of a custom `ApiClient` class to interact with a REST API. It fetches data from the JSONPlaceholder API twice, showcasing how caching can be used to improve performance by retrieving data from the cache on the second request. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** main.py

**4. Detailed Documentation:**

* **`main()`:**
    - **Description:** The main function of the script, responsible for initializing the `ApiClient`, making API requests, and printing the results.
    - **Parameters:** None
    - **Return Values:** None
    - **Important Logic:**
        1. Creates an instance of `ApiClient` with:
            - `base_url`: "https://jsonplaceholder.typicode.com" (the API endpoint)
            - `timeout`: 4 seconds (maximum time to wait for a response)
            - `retries`: 3 attempts before giving up on a request
        2. Prints "Pierwsze pobranie..." indicating the first API call.
        3. Calls `client.get("/todos/1")` to retrieve data from the "/todos/1" endpoint and stores the result in `result_1`.
        4. Prints `result_1`, which contains the JSON response from the API.
        5. Prints "Drugie pobranie (powinno użyć cache)...", indicating the second API call.
        6. Calls `client.get("/todos/1")` again to retrieve data from the same endpoint and stores the result in `result_2`.
        7. Prints `result_2`, which should be identical to `result_1` due to caching.

* **`ApiClient` (assumed based on import):**
    - This class is assumed to handle API interactions, including:
        - Constructing URLs
        - Sending HTTP requests using a library like `requests`
        - Parsing JSON responses
        - Implementing caching mechanisms for improved performance



**5. Pseudo Code:**

```
// Main Function: main()
  1. Create an instance of 'ApiClient' with the following parameters:
    - base_url: "https://jsonplaceholder.typicode.com"
    - timeout: 4 seconds
    - retries: 3 attempts
  2. Print "Pierwsze pobranie..."
  3. Call 'client.get("/todos/1")' to retrieve data from the API endpoint and store the result in 'result_1'.
  4. Print 'result_1', which contains the JSON response from the API.
  5. Print "Drugie pobranie (powinno użyć cache)...".
  6. Call 'client.get("/todos/1")' again to retrieve data from the same endpoint and store the result in 'result_2'.
  7. Print 'result_2', which should be identical to 'result_1' due to caching.



```

**6. Dependencies and Libraries:**

* **requests:** This Python library is used for making HTTP requests. Equivalent libraries in other languages include:
    - Java: `OkHttp`, `Apache HttpClient`
    - Python: `urllib` (built-in)
    - C++: `libcurl`



**7. Assumptions and Considerations:**

* The code assumes that the JSONPlaceholder API is available and functioning correctly.
* It relies on the `requests` library being installed in the environment where it's executed.




