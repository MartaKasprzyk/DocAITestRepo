![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates the usage of a custom `ApiClient` class to make asynchronous HTTP GET requests to a public API (JSONPlaceholder). It showcases how caching can be used to improve performance by retrieving data from the cache when possible. The script makes two requests to the same endpoint (`/todos/1`) and demonstrates that the second request utilizes cached data, resulting in faster retrieval.

**2. Package/module name:** None (it's a standalone module)

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()`:**
     - **Description:** This function is the entry point of the script. It initializes an `ApiClient` instance, makes two GET requests to the API, and prints the results.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:**
         1. Creates an instance of `ApiClient` with the base URL set to "https://jsonplaceholder.typicode.com", a timeout of 4 seconds, and a maximum of 3 retries for failed requests.
         2. Prints a message indicating the first request is being made.
         3. Calls the `get()` method on the `ApiClient` instance with the endpoint "/todos/1" to retrieve data. The result is stored in `result_1`.
         4. Prints the content of `result_1`.
         5. Prints a message indicating the second request is being made (which should utilize caching).
         6. Calls the `get()` method again with the same endpoint "/todos/1". The result is stored in `result_2`.
         7. Prints the content of `result_2`.

   - **`ApiClient`:** This class is defined in a separate file (`api_client.py`) and is responsible for making asynchronous HTTP GET requests to APIs. It incorporates caching, timeout handling, and retry mechanisms. (Refer to the documentation provided earlier for detailed information about the `ApiClient` class.)



**5. Pseudo Code:**

```
// Main Function: main()
  1. Create an instance of ApiClient with base_url "https://jsonplaceholder.typicode.com", timeout=4, retries=3.
  2. Print message: "Pierwsze pobranie..."
  3. Call the get() method on the ApiClient instance with endpoint "/todos/1". Store the result in variable result_1.
  4. Print the content of result_1.
  5. Print message: "Drugie pobranie (powinno u?y? cache)..."
  6. Call the get() method again on the ApiClient instance with endpoint "/todos/1". Store the result in variable result_2.
  7. Print the content of result_2.

// Note: The pseudocode assumes that the `ApiClient` class has already been defined and documented separately.



```


**6. Dependencies and Libraries:**

   - **`requests`:** This Python library is used to make HTTP requests. Equivalent libraries in other languages include:
      - Java: `OkHttp`, `Apache HttpClient`
      - JavaScript: `axios`, `fetch`
      - C++: `libcurl`



