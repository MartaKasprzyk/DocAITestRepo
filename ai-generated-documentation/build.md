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
     - **Parameters:** `id`: Specifies the plugin ID, in this case, "java".
     - **Important Logic:** This line automatically configures Gradle to handle common Java build tasks.

   - **`group = 'com.example'`**:
     - **Description:** Sets the group identifier for the project, used for organizing projects within a larger structure.
     - **Parameters:** `'com.example'`: The desired group ID.
     - **Important Logic:** This defines how the project is grouped with others in your organization or repository.

   - **`version = '1.0.0'`**:
     - **Description:** Sets the version number for the project, indicating its current release state.
     - **Parameters:** `'1.0.0'`: The desired version number.
     - **Important Logic:** This helps track different releases and versions of your project.

   - **`repositories { mavenCentral() }`**:
     - **Description:** Configures repositories where Gradle will search for dependencies.
     - **Parameters:** `mavenCentral()`: Adds the Maven Central repository, a vast collection of open-source Java libraries.
     - **Important Logic:** This ensures Gradle can find and download required dependencies like Guava.

   - **`dependencies { implementation 'com.google.guava:guava:33.0.0-jre' }`**:
     - **Description:** Defines a dependency on the Guava library, specifying its version and scope (implementation).
     - **Parameters:**
       - `implementation`: Specifies that this dependency is required for running the application.
       - `'com.google.guava:guava:33.0.0-jre'`: The dependency coordinates, including group ID, artifact ID, version, and classifier (jre).
     - **Important Logic:** This line adds Guava to your project's classpath, allowing you to use its functionalities in your code.

   - **`tasks.register('hello') { doLast { println 'Hello from Gradle' } }`**:
     - **Description:** Registers a custom task named "hello" that prints a message to the console when executed.
     - **Parameters:** `'hello'`: The name of the custom task.
     - **Important Logic:**
       - `doLast { ... }`: Defines the code to be executed when the task is run. In this case, it simply prints "Hello from Gradle" using `println`.

**5. Language Version:** Groovy (used for writing Gradle build scripts)

**6. Dependency Versions:**

   - Guava: 33.0.0-jre

**7. Pseudo Code:**



```
1. **Project Initialization:**
    - Set project group to "com.example".
    - Set project version to "1.0.0".
    - Apply the Java plugin.
2. **Dependency Management:**
    - Add Maven Central repository for dependency resolution.
    - Define a dependency on Guava library (version 33.0.0-jre).
3. **Task Definition:**
    - Register a custom task named "hello".
4. **Task Execution Logic:**
    - When the "hello" task is executed:
        - Print the message "Hello from Gradle" to the console.



```

**8. Dependencies and Plugins Equivalents:**

   - **Gradle:** This script uses Gradle's built-in features for dependency management and task definition. There are no specific plugins required.
   - **Maven:** In Maven, you would use a similar structure with `<dependencies>` and `<build>` sections. The `java` plugin is equivalent to the Java plugin in Gradle.

     ```xml
     <project xmlns="http://maven.apache.org/POM/4.0.0" ...>
       <dependencies>
         <dependency>
           <groupId>com.google.guava</groupId>
           <artifactId>guava</artifactId>
           <version>33.0.0-jre</version>
         </dependency>
       </dependencies>
     </project>
     ```

   - **npm:** npm doesn't directly support Java projects, but you could use tools like Gradle or Maven to manage your Java dependencies and then integrate with npm for JavaScript/TypeScript dependencies.



