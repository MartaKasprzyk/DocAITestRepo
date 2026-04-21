![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for python package 

This documentation provides a comprehensive overview of the Python package, detailing its functionalities, usage examples, and underlying concepts. The package includes tools for interacting with APIs, demonstrating best practices for making reliable and efficient API requests.  The `apiClient.py` module defines a custom `ApiClient` class that simplifies API interactions by incorporating features like caching, timeout handling, and retry mechanisms. This enhances performance and reliability when dealing with external APIs. 

The `main.py` script showcases the practical application of the `ApiClient` class by retrieving data from the JSONPlaceholder API twice. The first request fetches data as usual, while the second demonstrates how caching significantly improves performance by retrieving the same data directly from the cache instead of making a new network call.


## Table of Contents
- [apiClient.md](apiClient.md) 
  - **Description:** This file details the `ApiClient` class, explaining its functionalities, parameters, return values, and internal logic for handling API requests, caching, timeouts, and retries. It serves as a comprehensive guide to using this custom class for efficient and reliable API interactions.
- [main.md](main.md) 
  - **Description:** This file demonstrates the practical usage of the `ApiClient` class through a script that retrieves data from the JSONPlaceholder API. It showcases how caching improves performance by retrieving data from the cache on subsequent requests, highlighting the benefits of using the `ApiClient` for real-world applications.



