## LearnTrack 

### 1. Why did you use ArrayList instead of an array?
I used `ArrayList` to store Students, Courses, and Enrollments because it supports dynamic resizing, whereas arrays have a fixed size.</br>
**Advantages:**
- Can add and remove elements at runtime.
- Provides built-in methods like `add()`, `remove()` and `size()`.
- No need to manually manage collection size.</br>
**Example:**
```java
private ArrayList<Student> students = new ArrayList<>();
```

### 2. Where did you use static members and why?
I used static variables and methods in the `IdGenerator` utility class.

```java
private static int studentIdCounter = 100;

public static int getNextStudentId() {
    return ++studentIdCounter;
}
```
I used static because static counters are shared across all objects. Can maintain a common ID sequence. Static methods can be accessed directly using the class name without creating an object.</br>
**Example:**
```java
int id = IdGenerator.getNextStudentId();
```

### 3. Where did you use inheritance and what did you gain from it?
I created a parent class `Person` and extended it using `Student`.
```text
       Person
       /    \
   Student  Trainer
```
Through inheritance i gained below 
- **Code reusability:** Common fields like id, firstName, lastName, and email are defined only once in Person.
- **Reduced duplication:** Child classes inherit common properties and methods.
- **Constructor reuse:** Used `super()` to initialize parent class fields.
- **Polymorphism:** Student overrides the `getDisplayName()` method to provide specialized behavior.
**Example:**
```java
public String getDisplayName() {
    return "Student: " + super.getDisplayName();
}
```