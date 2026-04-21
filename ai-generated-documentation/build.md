![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## build.gradle Documentation

**1. Overview:**

This Gradle build script defines a basic Java project structure. It sets up the project's group, version, repositories for dependencies, includes a dependency on the Guava library, and defines a custom task named "hello" that prints a message to the console.

**2. Build Tool:** Gradle

**3. Script/File Name:** build.gradle

**4. Detailed Documentation:**

   - **`plugins { id 'java' }`**:
     - **Description:** Applies the Java plugin to the project, enabling features like compiling and running Java code.
     - **Parameters:** None.
     - **Important Logic:** This line configures Gradle to handle Java-specific tasks and dependencies.

   - **`group = 'com.example'`**:
     - **Description:** Sets the group identifier for the project, used in artifact coordinates (e.g., `com.example:my-project:1.0.0`).
     - **Parameters:** A string representing the group ID.
     - **Important Logic:** This defines a namespace for your project within Maven/Gradle repositories.

   - **`version = '1.0.0'`**:
     - **Description:** Sets the version number for the project, also used in artifact coordinates.
     - **Parameters:** A string representing the version number (e.g., "1.0.0").
     - **Important Logic:** This identifies a specific release of your project.

   - **`repositories { mavenCentral() }`**:
     - **Description:** Configures repositories where Gradle will search for dependencies. `mavenCentral()` adds the central Maven repository, containing a vast collection of open-source libraries.
     - **Parameters:** A list of repository configurations (e.g., `mavenCentral`, `gradlePluginPortal`).
     - **Important Logic:** This ensures Gradle can find and download required dependencies.

   - **`dependencies { implementation 'com.google.guava:guava:33.0.0-jre' }`**:
     - **Description:** Defines a dependency on the Guava library, specifying its group ID, artifact ID, and version. `implementation` indicates this is a runtime dependency required for your application to run.
     - **Parameters:** A string in the format "groupId:artifactId:version".
     - **Important Logic:** This adds the Guava library to your project's classpath, allowing you to use its functionalities.

   - **`tasks.register('hello') { doLast { println 'Hello from Gradle' } }`**:
     - **Description:** Registers a custom task named "hello". The `doLast` block defines the action executed when this task is run.
     - **Parameters:** A string representing the task name.
     - **Important Logic:** This creates a task that prints "Hello from Gradle" to the console when executed.

**5. Language Version:** Groovy (used for scripting in Gradle)

**6. Dependency Versions:**

   - `com.google.guava:guava:33.0.0-jre`

**7. Pseudo Code:**

1. **Project Initialization:**
    - Set project group to "com.example".
    - Set project version to "1.0.0".
2. **Dependency Management:**
    - Add Maven Central repository for dependency resolution.
    - Define a dependency on Guava library (version 33.0.0-jre).
3. **Task Registration:**
    - Register a custom task named "hello".
4. **Task Execution Logic:**
    - When the "hello" task is executed:
        - Print "Hello from Gradle" to the console.

**8. Dependencies and Plugins Equivalents:**

   - **Gradle Plugin (Java):** Equivalent plugins in other build tools are typically named similarly, e.g., Maven's `maven-compiler-plugin` or npm's `babel`.



