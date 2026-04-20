![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## index.js Documentation

**1. Overview:**

This JavaScript code demonstrates a simple use case of the `ApiClient` class to fetch data from a public API (JSONPlaceholder). It showcases how to make two GET requests to the same endpoint, highlighting the caching mechanism implemented in the `ApiClient` class. The first request fetches data from the server, while the second request utilizes cached data if available, demonstrating improved performance.

**2. Package/module name:** None specified in the code.

**3. Class/file name:** index.js

**4. Detailed Documentation:**

   - **`ApiClient` (Class):**
     - **Description:** This class is assumed to be defined in a separate file (`apiClient.js`) and provides an interface for making HTTP GET requests with features like caching, timeout handling, and retries. 
     - **Dependencies:**  Relies on the built-in `fetch` API for making HTTP requests.

   - **`index.js` (File):**
     - **Description:** This file demonstrates the usage of the `ApiClient` class to fetch data from an API. It showcases how to create an instance of the `ApiClient`, make GET requests, and handle potential errors.

   - **`async () => { ... }` (Anonymous Function):**
     - **Description:** An asynchronous function that encapsulates the main logic of the script. 
     - **Important Logic:**
        1. Creates an instance of the `ApiClient` class with the base URL "https://jsonplaceholder.typicode.com" and configuration options for timeout (4000 milliseconds) and retries (3 attempts).
        2. Uses a `try...catch` block to handle potential errors during API requests.
        3. Makes two GET requests using the `client.get()` method, first to "/todos/1" and then again to the same endpoint. The second request is expected to retrieve data from the cache if available.

**5. Key Variables and Data Structures:**

   - **`client`**: An instance of the `ApiClient` class used for making API requests.
   - **`result1`, `result2`**: Objects containing the fetched data from the API, potentially retrieved from the cache in the second request.


**6. Assumptions:**

   - The `apiClient.js` file exists and defines the `ApiClient` class as described.
   - The JSONPlaceholder API is accessible and returns valid JSON data for the specified endpoints.

**7. Dependencies:**

   - **`fetch` API**: This code relies on the built-in `fetch` API in modern web browsers to make HTTP requests.



**8. Pseudo Code:**


```
// Main Logic: index.js

1. Create an instance of the ApiClient class named 'client' with the following parameters:
   - Base URL: "https://jsonplaceholder.typicode.com"
   - Timeout: 4000 milliseconds
   - Retries: 3 attempts

2. Start a try block to handle potential errors during API requests.
   3. Print "Pierwsze pobranie..." (First retrieval...) to the console.
   4. Call the 'client.get("/todos/1")' method to make an asynchronous GET request to the specified endpoint and store the result in the 'result1' variable.
   5. Print the contents of 'result1' to the console.

   6. Print "\nDrugie pobranie (powinno u?y? cache)...\n" (Second retrieval (should use cache)...) to the console.
   7. Call the 'client.get("/todos/1")' method again to make another asynchronous GET request to the same endpoint and store the result in the 'result2' variable.
   8. Print the contents of 'result2' to the console.

9. End the try block.
10. If an error occurs during any API request:
    - Catch the error and print "B??d:" (Error:) followed by the error message to the console.



```