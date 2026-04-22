![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates a basic usage of the `ApiClient` class to interact with a public API (JSONPlaceholder). It fetches data from the `/todos/1` endpoint twice, showcasing how caching can be used for efficiency. The first request retrieves data directly from the API, while the second request leverages the cached response, demonstrating faster retrieval times.

**2. Package/module name:** None (assumed to be in the current directory)

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()` Function:**
     - **Description:** The entry point of the script, responsible for initializing the `ApiClient`, making API requests, and printing the results.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:**
       1. Creates an instance of `ApiClient` with specified base URL, timeout, and retries.
       2. Prints a message indicating the first API request.
       3. Calls the `get()` method on the `client` object to retrieve data from `/todos/1`.
       4. Prints the retrieved data (from the API).
       5. Prints a message indicating the second API request, which should utilize caching.
       6. Calls the `get()` method again for `/todos/1`, expecting a faster response due to caching.
       7. Prints the retrieved data (potentially from cache).

   - **`ApiClient` Class:** (Assumed to be defined in `api_client.py`)
     - **Description:** A class that encapsulates API interaction logic, including request handling, caching, and retry mechanisms. Refer to the separate documentation for `api_client.py` for detailed information about this class.

**5. Pseudo Code:**

```
// Main Function: main()

  1. Create an instance of ApiClient with:
    - base_url: "https://jsonplaceholder.typicode.com"
    - timeout: 4 seconds
    - retries: 3 attempts
  2. Print message: "Pierwsze pobranie..."
  3. Call client.get("/todos/1") to retrieve data from the API
  4. Print the retrieved data (result_1)
  5. Print message: "Drugie pobranie (powinno użyć cache)...".
  6. Call client.get("/todos/1") again to retrieve data from the API
  7. Print the retrieved data (result_2)



```

**Dependencies and Libraries:**

- **requests:** This Python library is used to make HTTP requests. Equivalent libraries in other languages include:
    - **Java:** `OkHttp`, `Apache HttpClient`
    - **Python:** `urllib` (built-in)
    - **JavaScript:** `axios`, `fetch`



