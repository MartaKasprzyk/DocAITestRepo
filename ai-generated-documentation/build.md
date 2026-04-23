![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## build.gradle Documentation

**1. Overview:**

This Gradle build script defines a basic Java project structure. It sets up the project's group, version, repositories for dependencies, includes a dependency on the Guava library, and defines a custom task named "hello" that prints a message to the console.

**2. Build Tool:** Gradle

**3. Script/File Name:** build.gradle

**4. Detailed Documentation:**

   - **`plugins { ... }` Section:**
     - **Description:**  Applies plugins to the project. In this case, it applies the `java` plugin, which provides essential functionalities for building Java projects in Gradle.
     - **Parameters:** Plugin IDs (e.g., 'java').

   - **`group = 'com.example'` and `version = '1.0.0'`:**
     - **Description:** Sets the project's group ID and version number, respectively. These are used for identifying and organizing projects within a larger build system.
     - **Parameters:** String values for the group ID and version.

   - **`repositories { ... }` Section:**
     - **Description:** Defines repositories where Gradle will search for dependencies. `mavenCentral()` adds the central Maven repository, which hosts a vast collection of open-source libraries.
     - **Parameters:** Repository URLs or identifiers (e.g., 'mavenCentral()').

   - **`dependencies { ... }` Section:**
     - **Description:** Specifies the project's dependencies on other libraries or modules. 
     - **Parameters:** Dependency declarations in the format `implementation 'groupId:artifactId:version'`.
     - **Important Logic:**  The script includes a dependency on the Guava library (`com.google.guava:guava:33.0.0-jre`).

   - **`tasks.register('hello') { ... }` Section:**
     - **Description:** Registers a custom task named "hello". Tasks are units of work that can be executed during the build process.
     - **Parameters:** Task name (e.g., 'hello').
     - **Important Logic:** The `doLast` block defines the action to be performed when the "hello" task is executed. In this case, it prints "Hello from Gradle" to the console.

**5. Language Version:** Groovy (Gradle build scripts are typically written in Groovy)

**6. Dependency Versions:**
   - `com.google.guava:guava:33.0.0-jre`

**7. Pseudo Code:**

```
1. Project Initialization:
    - Set project group ID to "com.example".
    - Set project version to "1.0.0".
    - Apply the 'java' plugin for Java project support.

2. Dependency Management:
    - Add Maven Central repository for dependency resolution.
    - Declare a dependency on Guava library (version 33.0.0-jre).

3. Task Registration:
    - Register a custom task named "hello".

4. Task Execution Logic:
    - When the "hello" task is executed:
        - Print the message "Hello from Gradle" to the console.



```


**8. Dependencies and Plugins Equivalents:**

* **Gradle:** This script uses Gradle's built-in features for dependency management and task execution. 
* **Maven:** In Maven, you would use a similar structure with `<dependencies>` and `<build>` sections in your `pom.xml` file. The equivalent plugin for the Java project is the standard "maven-compiler-plugin".

* **npm (JavaScript):** npm doesn't have direct equivalents to Gradle's plugins or tasks. You would manage dependencies using `package.json` and use scripts within that file for build logic.



