![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for python package 

This documentation provides a comprehensive overview of the Python package, detailing its functionalities, usage examples, and underlying concepts. The package includes tools for interacting with APIs, simplifying common tasks, and enhancing code efficiency.  The `apiClient.py` module defines a class that streamlines making HTTP GET requests to remote APIs, incorporating features like caching and retry mechanisms for improved performance and reliability. The `main.py` script demonstrates the usage of this `ApiClient` class by retrieving data from a public API (JSONPlaceholder) and showcasing how caching is utilized to optimize subsequent requests.

## Table of Contents
- [apiClient.md](apiClient.md) 
  - **Description:** This file details the functionality and implementation of the `ApiClient` class, which simplifies making HTTP GET requests to APIs with features like caching and retry mechanisms. It includes a description of the class's methods, parameters, return values, and assumptions.
- [main.md](main.md) 
  - **Description:** This file demonstrates how to use the `ApiClient` class by retrieving data from a public API (JSONPlaceholder). It showcases the caching mechanism implemented in the `ApiClient` by making two requests to the same endpoint – the second request utilizes cached data, demonstrating improved performance.



