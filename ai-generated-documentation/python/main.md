![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates the usage of a custom `ApiClient` class to make HTTP GET requests to a public API (JSONPlaceholder). It showcases basic functionalities like retrieving data from an API endpoint, utilizing caching for improved performance, and handling potential errors during the request process. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()` (Function):**
     - **Description:** This function orchestrates the interaction with the `ApiClient` to fetch data from the API and demonstrates the caching mechanism.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:**
        1. Creates an instance of the `ApiClient` class, configuring its base URL, timeout, and retry attempts.
        2. Makes a GET request to `/todos/1` using `client.get()`. Prints the response data (which includes information about a specific todo item).
        3. Makes another GET request to `/todos/1` without explicitly changing any parameters. Due to caching, this request should retrieve data directly from the cache, resulting in faster execution and potentially different output compared to the first request.

   - **`ApiClient` (Class):** 
      - This class is defined in a separate file (`api_client.py`) and is not fully documented here. However, it's crucial to understand that `ApiClient` handles the core logic for making HTTP requests, including:
         - Constructing URLs based on the provided base URL and endpoint.
         - Making GET requests using the `requests` library.
         - Implementing a retry mechanism in case of network errors or server issues.
         - Caching previously fetched data to improve performance for subsequent requests to the same endpoint.

**5. Dependencies:**

   - **requests**: This code relies on the `requests` Python library for making HTTP requests. In other languages, equivalent libraries include:
      - Java: OkHttp, Apache HttpClient
      - Python: urllib3
      - C++: libcurl
      - JavaScript: Axios, Fetch API



**6. Pseudo Code:**

```
// Function: main()
  1. Create an instance of ApiClient with specified base URL, timeout, and retries.
  2. Print "Pierwsze pobranie..." message.
  3. Call the get() method on the ApiClient instance with endpoint "/todos/1".
  4. Print the returned result (data from the API).
  5. Print "Drugie pobranie (powinno u?y? cache)...".
  6. Call the get() method again on the same ApiClient instance with endpoint "/todos/1".
  7. Print the returned result (potentially cached data).

```



