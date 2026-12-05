### 1. JDK version used
```bash
java -version
```
```text
java version "21.0.12.1" 2026-08-18 LTS
Java(TM) SE Runtime Environment (build 21.0.12.1+1-LTS-4)
Java HotSpot(TM) 64-Bit Server VM (build 21.0.12.1+1-LTS-4, mixed mode, sharing)
```

### 2. Screenshots or brief explanation of “Hello World” program run.
The Hello World program is the simplest Java program used to understand the basic structure and execution of a Java application.
#### Source Code
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```
#### Execution Steps
**Step 1: Create the source file**</br>
Save the Java program in a file named `HelloWorld.java`.

**Step 2: Compile the program**</br>
Execute the following command in the terminal:
```bash
javac HelloWorld.java
```
The Java compiler (`javac`) converts the source code into bytecode and generates a `HelloWorld.class` file.

**Step 3: Execute the program**</br>
Run the following command:
```bash
java HelloWorld
```
The JVM (Java Virtual Machine) loads and executes the compiled bytecode. 
**Step 4: View the output**</br>
```text
Hello World
```

#### Java Execution Process
Java follows a two-step execution process:
1. **Compilation:** The Java compiler converts source code (`.java`) into platform-independent bytecode (`.class`).
2. **Execution:** The JVM loads and executes the bytecode using an interpreter and JIT (Just-In-Time) compiler.

The Java launcher loads the specified class and looks for the standard entry-point method `public static void main(String[] args)`. Since it is static, it can be invoked without creating an object. The JVM then starts executing the statements inside the main method.