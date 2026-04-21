![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a simple `ApiClient` class for making API requests with built-in caching, timeout handling, and retry mechanisms to improve reliability and performance. It utilizes the `requests` library for making HTTP requests and stores cached data in a dictionary. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient(self, base_url, timeout=5, retries=2)` Constructor**:
     - **Description:** Initializes an `ApiClient` object with a base URL for API requests and optional configuration parameters: `timeout` (in seconds) for request timeouts and `retries` for the number of times to retry failed requests.
     - **Parameters:** 
        - `base_url`: The base URL of the API (string). Required.
        - `timeout`: The maximum time in seconds to wait for a response (number, default: 5).
        - `retries`: The number of times to retry a failed request (number, default: 2).
     - **Return Values:** None.

   - **`get(self, endpoint)` Method**:
     - **Description:** Makes a GET request to the specified API endpoint and returns the response data. It utilizes caching, timeout handling, and retries for improved performance and reliability.
     - **Parameters:** 
        - `endpoint`: The relative path to the API endpoint (string). Required.
     - **Return Values:** An object containing:
        - `"from_cache"`: A boolean indicating whether the data was retrieved from the cache (True) or fetched from the server (False).
        - `"data"`: The parsed JSON response data.
     - **Important Logic:**
        1. Constructs the full API URL by combining the `base_url` and `endpoint`.
        2. Checks if the request URL is already cached. If so, returns the cached data.
        3. Implements a retry mechanism with up to `retries` attempts.
        4. Uses a timeout of `self.timeout` seconds for each request.
        5. Throws an exception if the HTTP response status code is not in the 200-299 range.
        6. Parses the JSON response data and stores it in the cache for future use.

   - **`cache` Attribute**:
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
  3. Initialize `attempt` counter to 0.
  4. Loop until `attempt` exceeds `self.retries`:
     - Try:
       - Make a GET request to the constructed URL using `requests.get()` with timeout set to `self.timeout`.
       - Check if the response status code is in the range of 200-299 (successful):
         - If yes, parse the JSON response data and store it in `self.cache` under the corresponding URL key.
         - Return a dictionary containing `"from_cache": False` and `"data"` with the parsed response data.
       - If no, raise an exception with the HTTP error code.
     - Except:
       - Increment `attempt` counter.
       - If `attempt` exceeds `self.retries`, raise a `RuntimeError` indicating all retries failed.
       - Wait for 0.5 seconds before retrying (backoff).



```

**6. Dependencies and Libraries:**

- **`requests`**: This code relies on the `requests` library for making HTTP requests.
    - **Equivalent Libraries in Other Languages:**
        - **Java**: `OkHttp`, Apache HttpClient
        - **Python**:  (already used)
        - **C++**: libcurl



