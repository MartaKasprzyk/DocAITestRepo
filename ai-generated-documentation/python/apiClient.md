![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a simple `ApiClient` class for making HTTP GET requests to APIs with built-in caching, timeout handling, and retry mechanisms. It aims to provide a robust and efficient way to interact with external APIs.

**2. Package/module name:** None specified in the code.

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient(self, base_url, timeout=5, retries=2)` Constructor**:
     - **Description:** Initializes an `ApiClient` object with a base URL for API requests and optional configuration parameters. 
     - **Parameters:** 
        - `base_url`: A string representing the base URL of the API (required).
        - `timeout`: The maximum time in seconds to wait for a response (default: 5 seconds).
        - `retries`: The number of times to retry a failed request (default: 2).
     - **Return Values:** None.

   - **`get(self, endpoint)` Method**:
     - **Description:** Makes an asynchronous GET request to the specified API endpoint and returns the response data. It utilizes caching, timeout handling, and retries for improved performance and robustness.
     - **Parameters:** 
        - `endpoint`: A string representing the relative path to the API endpoint (required).
     - **Return Values:** An object containing:
        - `"from_cache"`: A boolean indicating whether the data was retrieved from the cache (true) or fetched from the server (false).
        - `"data"`: The parsed JSON response data.
     - **Important Logic:**
        1. Constructs the full API URL by combining the `base_url` and `endpoint`.
        2. Checks if the request URL is already cached. If so, returns the cached data.
        3. Implements a retry mechanism with a maximum of `retries` attempts.
        4. Uses a timeout to abort requests after `timeout` seconds.
        5. Throws an exception if the HTTP response status code is not 200.
        6. Parses the JSON response data and stores it in the cache for future use.

   - **`cache` Attribute**:
     - **Description:** A dictionary used to store cached API responses. The keys are API URLs, and the values are the corresponding JSON response data.


**5. Dependencies and Libraries:**

   - **requests**: This code relies on the `requests` library for making HTTP requests in Python. 
      - Equivalent libraries in other languages:
         - Java: OkHttp, Apache HttpClient
         - JavaScript: Axios, Fetch API
         - C++: libcurl



**6. Pseudo Code:**

```
// Class: ApiClient

// Constructor: __init__(self, base_url, timeout=5, retries=2)
  1. Initialize self.base_url with the provided base URL.
  2. Set self.timeout to the provided timeout value (default 5 seconds).
  3. Set self.retries to the provided retry count (default 2).
  4. Create an empty dictionary, self.cache, to store cached API responses.

// Method: get(self, endpoint)
  1. Construct the full API URL by combining self.base_url and the provided endpoint.
  2. Check if the constructed URL exists in self.cache:
    - If yes, return a dictionary containing "from_cache": True and the cached data associated with the URL.
  3. Initialize attempt counter to 0.
  4. While attempt is less than or equal to self.retries:
    - Try to make a GET request to the constructed API URL using requests.get() with the specified timeout.
    - Check the response status code:
      - If the status code is 200 (successful):
        - Parse the JSON response data.
        - Store the parsed data in self.cache with the constructed URL as the key.
        - Return a dictionary containing "from_cache": False and the parsed data.
      - If the status code is not 200:
        - Raise an exception indicating an HTTP error with the status code.
    - If the request fails (e.g., timeout or other exceptions):
      - Increment the attempt counter.
      - Wait for 0.5 seconds before retrying.
      - If attempts exceed self.retries, raise a RuntimeError indicating all retries failed.



```