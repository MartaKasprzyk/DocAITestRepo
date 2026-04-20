![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a class named `ApiClient` that provides a simplified interface for making HTTP GET requests to APIs. It incorporates features like caching, timeout handling, and retry mechanisms to enhance reliability and performance. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient` (Class):**
     - **Description:** This class encapsulates functionality for making HTTP GET requests to APIs, incorporating caching, timeout handling, and retry mechanisms. 
     - **Parameters:**
        - `base_url`: (str) The base URL of the API being accessed.
        - `timeout`: (int, optional) Timeout in seconds for each request (default: 5).
        - `retries`: (int, optional) Number of retries to attempt if a request fails (default: 2).

     - **Attributes:**
        - `base_url`: (str) Stores the base URL of the API.
        - `timeout`: (int) Stores the timeout value for requests.
        - `retries`: (int) Stores the number of retry attempts allowed.
        - `cache`: (dict) A dictionary used to store previously fetched data, enabling caching for subsequent requests to the same endpoint.

     - **Methods:**
        - **`get(self, endpoint)`:**
           - **Description:** Makes a GET request to the specified API endpoint and returns the response data. It utilizes caching to retrieve data from the cache if available, improving performance.
           - **Parameters:**
              - `endpoint`: (str) The relative path to the API endpoint.
           - **Return Values:**
              - A dictionary containing:
                 - `"from_cache"`: (bool) Indicates whether the data was retrieved from the cache or fetched from the server.
                 - `"data"`: (dict/list) The JSON response data from the API.
           - **Important Logic:**
              1. Checks if the requested URL is already present in the `cache`. If so, it returns the cached data with `"from_cache": True`.
              2. Implements a retry mechanism using a `while` loop that attempts to make the request up to `retries` times.
              3. For each attempt:
                 - Makes an HTTP GET request using the `requests` library with the specified timeout.
                 - Checks the response status code. If it's not 200 (OK), raises an exception with the error code.
                 - Parses the JSON response data and stores it in the `cache`.
              4. Returns the fetched data with `"from_cache": False` if the request was successful.
              5. Raises a `RuntimeError` if all retries fail, indicating persistent connection issues or server errors.



**5. Dependencies:**

   - **requests**: This code relies on the `requests` library for making HTTP requests. In other languages, equivalent libraries include:
      - Java: OkHttp, Apache HttpClient
      - Python: urllib3
      - C++: libcurl
      - JavaScript: Axios, Fetch API



**6. Pseudo Code:**

```
// Class: ApiClient

// Method: get(endpoint)
  1. Check if the URL for 'endpoint' exists in the cache:
    - If yes, return data from cache with "from_cache": True
  2. Initialize attempt counter to 0
  3. While attempt is less than or equal to retries:
    - Try to make a GET request to the constructed URL using requests library with timeout specified:
      - If response status code is 200 (OK):
        - Parse JSON data from response
        - Store parsed data in cache for future use
        - Return data with "from_cache": False
      - Otherwise, raise an exception with the HTTP error code
    - Increment attempt counter
    - If attempt exceeds retries:
      - Raise a RuntimeError indicating all attempts failed

```



