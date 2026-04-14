![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a simple `ApiClient` class for making asynchronous HTTP GET requests to APIs. It incorporates caching to improve performance by retrieving data from the cache when possible, along with retry mechanisms and timeout handling to ensure reliable data retrieval. 

**2. Package/module name:** None (it's a standalone module)

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient(self, base_url, timeout=5, retries=2)`:**
     - **Description:** This is the constructor for the `ApiClient` class. It initializes an instance of the `ApiClient` with the base URL of the API and optional configuration parameters: `timeout` (in seconds) for request timeouts and `retries` (number of attempts) for failed requests.
     - **Parameters:**
         - `base_url`: The base URL of the API (String). Required.
         - `timeout`: The maximum time in seconds to wait for a response (Number, default is 5).
         - `retries`: The number of times to retry a failed request (Number, default is 2).
     - **Return Values:** None.

   - **`get(self, endpoint)`:**
     - **Description:** This method makes an asynchronous GET request to the specified endpoint on the API. It utilizes caching, timeout handling, and retries to ensure reliable data retrieval.
     - **Parameters:** 
         - `endpoint`: The relative path to the API endpoint (String). Required.
     - **Return Values:** An object containing:
         - `from_cache`: A boolean indicating whether the data was retrieved from the cache (Boolean).
         - `data`: The response data as a JSON object (Object).
     - **Important Logic:**
         1. Constructs the full URL by combining the `base_url` and `endpoint`.
         2. Checks if the request URL is already cached. If so, returns the cached data.
         3. Implements a retry mechanism with a maximum of `retries` attempts.
         4. Uses a timeout to abort requests after `timeout` seconds.
         5. Throws an exception if the HTTP response status code is not in the 200-299 range.
         6. Parses the JSON response data and stores it in the cache for future use.

   - **`cache`:**
     - **Description:** A dictionary used to store cached API responses. The keys are URLs, and the values are the corresponding JSON data.


**5. Pseudo Code:**



```
// Class: ApiClient

// Constructor: __init__(self, base_url, timeout=5, retries=2)
  1. Initialize instance variables:
     - self.base_url = base_url
     - self.timeout = timeout
     - self.retries = retries
     - self.cache = {} // Empty dictionary for caching

// Method: get(self, endpoint)
  1. Construct the full URL by combining self.base_url and endpoint.
  2. Check if the URL is in the cache:
     - If yes, return a dictionary with "from_cache": True and "data": cached data.
  3. Attempt to make the GET request using requests.get() with timeout and retries:
     - Loop until successful or retries are exhausted:
       - Try:
         - Send GET request to the constructed URL.
         - Check response status code:
           - If 200-299, parse JSON data, store it in cache, and return a dictionary with "from_cache": False and "data": parsed data.
           - If not 200-299, raise an exception with the HTTP error code.
       - Except:
         - Increment retry counter.
         - If retries exceeded, raise a RuntimeError with details about failed attempts.
         - Otherwise, wait for 0.5 seconds before retrying.



```

**6. Dependencies and Libraries:**

   - **`requests`:** This library is used to make HTTP requests in Python. Equivalent libraries in other languages include:
      - Java: `OkHttp`, `Apache HttpClient`
      - JavaScript: `axios`, `fetch`
      - C++: `libcurl`



