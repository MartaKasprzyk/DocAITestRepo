![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a class named `ApiClient` that provides a simplified interface for making asynchronous HTTP GET requests to APIs. It incorporates features like caching, timeout handling, and retry mechanisms to ensure reliable data retrieval. 

**2. Package/module name:** None (it's a standalone module)

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient(self, base_url, timeout=5, retries=2)`:**
     - **Description:** This is the constructor for the `ApiClient` class. It initializes an instance of the `ApiClient` with the base URL of the API, a timeout value for requests, and the number of retry attempts allowed.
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
         - `"from_cache"`: A boolean indicating whether the data was retrieved from the cache (Boolean).
         - `"data"`: The response data as a Python dictionary (Dictionary).
     - **Important Logic:**
         1. Constructs the full URL by combining the `base_url` and `endpoint`.
         2. Checks if the request URL is already cached. If so, returns the cached data.
         3. Implements a retry mechanism with a maximum of `retries` attempts.
         4. Uses a timeout to abort requests after `timeout` seconds.
         5. Raises an exception if the HTTP response status code is not 200 (OK).
         6. Parses the JSON response data and stores it in the cache for future use.

   - **`self.cache`:**
     - **Description:** A dictionary used to store cached API responses. The keys are URLs, and the values are the corresponding response data.


**5. Dependencies and Libraries:**

   - **requests:** This code relies on the `requests` library for making HTTP requests. Equivalent libraries in other languages include:
      - Java: OkHttp, Apache HttpClient
      - Python: urllib3
      - C++: libcurl



**6. Pseudo Code:**



```
// Class: ApiClient

// Method: __init__(self, base_url, timeout=5, retries=2)
  1. Initialize self.base_url with the provided base_url.
  2. Initialize self.timeout with the provided timeout value (default 5 seconds).
  3. Initialize self.retries with the provided retry count (default 2).
  4. Initialize self.cache as an empty dictionary.

// Method: get(self, endpoint)
  1. Construct the full URL by combining self.base_url and the endpoint.
  2. Check if the constructed URL exists in self.cache:
    - If yes, return a dictionary containing "from_cache": True and "data": the cached data for that URL.
  3. Initialize attempt counter to 0.
  4. While attempt is less than or equal to self.retries:
    - Try:
      1. Make an HTTP GET request to the constructed URL using requests.get() with timeout set to self.timeout.
      2. Check if the response status code is 200 (OK):
        - If yes, parse the JSON response data and store it in self.cache using the constructed URL as the key.
        - Return a dictionary containing "from_cache": False and "data": the parsed response data.
      3. If the response status code is not 200:
        - Raise an Exception with the HTTP error message.
    - Except:
      1. Increment the attempt counter.
      2. If the attempt count exceeds self.retries, raise a RuntimeError indicating that all retries failed.
      3. Wait for 0.5 seconds before retrying.



```




