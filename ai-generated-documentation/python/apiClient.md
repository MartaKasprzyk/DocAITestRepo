![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python file defines a class `ApiClient` that simplifies making HTTP GET requests to a remote API. It includes features like caching responses for efficiency and retrying failed requests with exponential backoff. 

**2. Package/module name:**  api_client (assuming this is the module's name)

**3. Class/file name:** ApiClient

**4. Detailed Documentation:**

   - **`__init__(self, base_url, timeout=5, retries=2)`:**
     - **Description:** Initializes an instance of the `ApiClient`. 
     - **Parameters:**
       - `base_url`: (string) The base URL of the API.
       - `timeout`: (int, optional) Timeout for each request in seconds (default: 5).
       - `retries`: (int, optional) Number of times to retry a failed request (default: 2).
     - **Return Values:** None
     - **Important Logic:** Sets up instance variables for the base URL, timeout, retries, and an empty cache dictionary.

   - **`get(self, endpoint)`:**
     - **Description:** Sends a GET request to the specified API endpoint and returns the response data. 
     - **Parameters:**
       - `endpoint`: (string) The relative path to the API endpoint.
     - **Return Values:** A dictionary containing:
       - `"from_cache"`: (boolean) True if the data was retrieved from the cache, False otherwise.
       - `"data"`: (dict/list/etc.) The parsed JSON response data.
     - **Important Logic:** 
       1. Constructs the full URL by combining the base URL and endpoint.
       2. Checks if the request URL is already in the cache. If so, returns the cached data.
       3. Performs up to `retries` attempts to make the request:
          - Uses `requests.get()` with the specified timeout.
          - Raises an exception if the HTTP status code is not 200.
          - Parses the JSON response and stores it in the cache.
       4. Returns the parsed data along with a flag indicating whether it was retrieved from the cache.

**5. Pseudo Code:**


```
// Class: ApiClient

// Method: __init__(self, base_url, timeout=5, retries=2)
  1. Set self.base_url to base_url
  2. Set self.timeout to timeout (default 5 seconds)
  3. Set self.retries to retries (default 2)
  4. Create an empty dictionary self.cache

// Method: get(self, endpoint)
  1. Construct full URL by combining self.base_url and endpoint
  2. Check if the full URL is in self.cache:
    - If yes, return data from cache with "from_cache": True
  3. Attempt to make request up to self.retries times:
    - Use requests.get() with constructed URL and timeout
    - Handle potential exceptions:
      - If HTTP status code is not 200:
        - Raise an exception with the error status code
      - Other exceptions:
        - Increment attempt counter
        - If attempts exceed retries, raise a RuntimeError with details
        - Otherwise, wait for 0.5 seconds before retrying
    - If request successful:
      - Parse JSON response data
      - Store data in self.cache using the full URL as key
      - Return parsed data with "from_cache": False



```

**Dependencies and Libraries:**

* **requests:** This library is used for making HTTP requests. Equivalent libraries in other languages include:
    * Java: OkHttp, Apache HttpClient
    * Python: `urllib` (built-in)
    * C++: libcurl 




