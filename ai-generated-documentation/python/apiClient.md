![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a class `ApiClient` that simplifies making HTTP GET requests to a remote API. It includes features like caching responses for efficiency, retrying failed requests, and handling potential errors. 

**2. Package/module name:**  None (standalone file)

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **Class `ApiClient`:**
     - **Description:** A class that provides a convenient interface for making HTTP GET requests to an API, incorporating caching and retry mechanisms.
     - **Parameters:**
       - `base_url`: (str) The base URL of the API.
       - `timeout`: (int, optional) Timeout in seconds for each request (default: 5).
       - `retries`: (int, optional) Number of times to retry a failed request (default: 2).

     - **Methods:**
       - **`__init__(self, base_url, timeout=5, retries=2)`:**
         - **Description:** Initializes the `ApiClient` object. Sets up the base URL, timeout, retry count, and an empty cache dictionary.
         - **Parameters:**
           - `base_url`: (str) The base URL of the API.
           - `timeout`: (int, optional) Timeout in seconds for each request (default: 5).
           - `retries`: (int, optional) Number of times to retry a failed request (default: 2).

       - **`get(self, endpoint)`:**
         - **Description:** Sends a GET request to the specified API endpoint and returns the response data. Utilizes caching for efficiency and retries on failures.
         - **Parameters:**
           - `endpoint`: (str) The relative path to the API endpoint.
         - **Return Values:**
           - A dictionary containing:
             - `"from_cache"`: (bool) True if the response was retrieved from cache, False otherwise.
             - `"data"`: (dict/list/etc.) The parsed JSON data from the API response.

   - **Variables and Data Structures:**
     - `self.base_url`: (str) Stores the base URL of the API.
     - `self.timeout`: (int) Sets the timeout for HTTP requests.
     - `self.retries`: (int) Defines the maximum number of retries for failed requests.
     - `self.cache`: (dict) A dictionary to store cached API responses, keyed by URL.

   - **Assumptions and Dependencies:**
     - The code assumes the presence of the `requests` library for making HTTP requests. 


**5. Pseudo Code:**



```
// Class: ApiClient

// Method: __init__(self, base_url, timeout=5, retries=2)
  1. Initialize self.base_url with the provided base_url.
  2. Set self.timeout to the provided timeout value (default 5 seconds).
  3. Set self.retries to the provided retry count (default 2).
  4. Create an empty dictionary, self.cache, to store cached responses.

// Method: get(self, endpoint)
  1. Construct the full API URL by combining self.base_url and the endpoint.
  2. Check if the constructed URL exists in self.cache:
    - If yes, return the cached data along with a "from_cache" flag set to True.
  3. Initialize attempt counter to 0.
  4. While attempt is less than or equal to self.retries:
    - Try:
      - Send a GET request to the constructed URL using requests library with timeout specified in self.timeout.
      - Check if the response status code is 200 (successful):
        - If yes, parse the JSON response data and store it in self.cache using the constructed URL as key.
        - Return the parsed data along with a "from_cache" flag set to False.
    - Except Exception:
      - Increment attempt counter.
      - If attempt exceeds retries, raise a RuntimeError indicating failure after all attempts.
      - Otherwise, wait for 0.5 seconds (backoff) before retrying.



```

**Library Recommendations:**


* **Python:** The code already uses the `requests` library, which is widely used and well-maintained.
* **Java:** Consider using the `OkHttp` or `Apache HttpClient` libraries for making HTTP requests.
* **C++:**  The `libcurl` library is a popular choice for C++ applications.



