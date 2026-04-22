![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a simple `ApiClient` class for making API requests with caching capabilities. It handles retries in case of network issues and implements basic error handling. The `get()` method allows fetching data from an API endpoint, utilizing a cache to improve performance for subsequent requests to the same URL. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient(self, base_url, timeout=5, retries=2)` Constructor**:
     - **Description:** Initializes an `ApiClient` object with a base URL for API requests and optional configuration parameters: `timeout` (in seconds) for request timeouts and `retries` for the number of retry attempts.
     - **Parameters:** 
        - `base_url`: A string representing the base URL of the API (required).
        - `timeout`: The maximum time in seconds to wait for a response (default: 5).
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
        5. Throws an exception if the HTTP response status code is not 200 (OK).
        6. Parses the JSON response data and stores it in the cache for future use.

   - **`self.cache`**:
     - **Description:** A dictionary used to store cached API responses. The keys are the API URLs, and the values are the corresponding JSON response data.


**5. Pseudo Code:**



```
// Class: ApiClient

// Constructor: __init__(self, base_url, timeout=5, retries=2)
  1. Set `self.base_url` to the provided `base_url`.
  2. Set `self.timeout` to the provided `timeout` value (default 5 seconds).
  3. Set `self.retries` to the provided `retries` value (default 2).
  4. Initialize an empty dictionary `self.cache` to store cached data.

// Method: get(self, endpoint)
  1. Construct the full API URL by combining `self.base_url` and `endpoint`.
  2. Check if the constructed URL exists in `self.cache`:
    - If yes, return a dictionary containing `"from_cache": True` and `"data"` with the cached data.
  3. Initialize an attempt counter `attempt` to 0.
  4. While `attempt` is less than or equal to `self.retries`:
    - Try:
      1. Make a GET request to the constructed API URL using `requests.get()`, setting the timeout to `self.timeout`.
      2. Check if the response status code is 200 (OK):
        - If yes, parse the JSON response data and store it in `self.cache` with the API URL as the key.
        - Return a dictionary containing `"from_cache": False` and `"data"` with the parsed JSON data.
      3. If the status code is not 200, raise an exception with the HTTP error code.
    - Except:
      1. Increment `attempt` counter.
      2. If `attempt` exceeds `self.retries`, raise a `RuntimeError` indicating that all retries failed.
      3. Wait for 0.5 seconds using `time.sleep(0.5)`.

```



**6. Dependencies and Libraries:**

- **`requests`**: This code relies on the `requests` library for making HTTP requests.


  - **Equivalent Libraries in Other Languages:**
    - **Java**: `OkHttp`, `Apache HttpClient`
    - **Python**: `urllib` (built-in)
    - **C++**: `libcurl`



