![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for python package 

This documentation provides a comprehensive overview of the Python package, detailing its functionalities, usage examples, and underlying concepts. The package includes tools for interacting with APIs, demonstrating best practices for making asynchronous requests, handling retries, and utilizing caching mechanisms to enhance performance.  The `apiClient.py` module defines a custom `ApiClient` class that simplifies API interactions by abstracting away complexities like request handling, error management, and caching. 

The `main.py` script showcases a practical use case of the `ApiClient` class, demonstrating how to retrieve data from the JSONPlaceholder API twice, highlighting the efficiency gains achieved through caching for subsequent requests to the same endpoint.  


## Table of Contents
- [apiClient.md](apiClient.md) 
  - **Description:** This file details the functionality and usage of the `ApiClient` class, which simplifies API interactions by handling requests, retries, and caching. It includes a description of the constructor parameters, methods like `get()`, and the internal cache mechanism.
- [main.md](main.md) 
  - **Description:** This file demonstrates a practical example of using the `ApiClient` class to retrieve data from the JSONPlaceholder API. It showcases how to initialize the client, make API requests, and interpret the returned data, emphasizing the benefits of caching for repeated requests to the same endpoint.



