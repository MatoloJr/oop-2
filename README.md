# OOP 2 Practice (Java)

This repository contains beginner-friendly Java examples focused on Object-Oriented Programming (OOP) and arrays.  
Each file demonstrates a specific concept with simple, runnable code.

## Topics Covered

- Classes and Objects
- Constructors
- Encapsulation (getters/setters)
- Inheritance
- Abstraction (abstract classes/methods)
- Polymorphism (method overriding)
- Function/Method Overloading
- Multidimensional Arrays (2D arrays)

## Project Structure

- `constructors.java`  
  Demonstrates constructor usage with a `Person` class:
  - Attributes: `name`, `age`
  - Parameterized constructor
  - Instance method `displayInfo()`
  - Object creation in `main()`

- `function_overloading.java`  
  Demonstrates compile-time polymorphism (method overloading) using `Calculator`:
  - `add(int, int)`
  - `add(double, double)`
  - `add(int, int, int)`

- `function_overriding.java`  
  Demonstrates runtime polymorphism (method overriding):
  - Base class `Animal`
  - Subclasses `Dog` and `Cat`
  - Upcasting (`Animal a1 = new Dog()`)
  - Dynamic method dispatch via `speak()`

- `multi_dimentioanl_array.java`  
  Demonstrates 2D arrays:
  - Declaration/initialization of a 3x3 matrix
  - Accessing specific elements
  - Nested loops for traversal/printing

- `oop_concepts.java`  
  Demonstrates core OOP concepts in one example:
  - Abstract class `Animal`
  - Encapsulation (`private name` + getter/setter)
  - Inheritance (`Dog`, `Cat`)
  - Polymorphism (`makeSound()` overriding)
  - Abstraction (`abstract makeSound()`)

## How to Run

> These are standalone examples. Compile and run one file at a time.

### 1) Open terminal in this folder

```powershell
cd "c:\Users\matol\IdeaProjects\OOP 2 .. code"
```

### 2) Compile and run

Examples:

```powershell
javac constructors.java
java Person
```

```powershell
javac function_overloading.java
java Calculator
```

```powershell
javac function_overriding.java
java TestPolymorphism
```

```powershell
javac multi_dimentioanl_array.java
java MultiDimensionalArrayDemo
```

```powershell
javac oop_concepts.java
java Main
```

## Important Java Naming Note

In Java, a `public class` name **must match** the filename.

Current files use these public classes:
- `constructors.java` -> `public class Person`
- `function_overloading.java` -> `public class Calculator`
- `function_overriding.java` -> `public class TestPolymorphism`
- `multi_dimentioanl_array.java` -> `public class MultiDimensionalArrayDemo`
- `oop_concepts.java` -> `public class Main`

If your compiler reports filename/classname mismatch, rename files to:
- `Person.java`
- `Calculator.java`
- `TestPolymorphism.java`
- `MultiDimensionalArrayDemo.java`
- `Main.java`

## Sample Outputs

### Constructors (`Person`)
- `Name: Alice, Age: 25`
- `Name: Bob, Age: 30`

### Function Overloading (`Calculator`)
- `add(int, int): 8`
- `add(double, double): 8.7`
- `add(int, int, int): 6`

### Function Overriding (`TestPolymorphism`)
- `The dog barks.`
- `The cat meows.`

### 2D Array (`MultiDimensionalArrayDemo`)
- `Element at row 1, column 2: 6`
- Matrix output:
  - `1 2 3`
  - `4 5 6`
  - `7 8 9`

### OOP Concepts (`Main`)
- `Rex is eating.`
- `Whiskers is eating.`
- `Rex says: Woof!`
- `Whiskers says: Meow!`
- `Dog's name: Rex`

## Learning Tips

- Start with `constructors.java` and `function_overloading.java` first (easier concepts).
- Move to `function_overriding.java` to understand runtime polymorphism.
- Use `oop_concepts.java` as the combined, full OOP reference.
- Edit values/names and rerun to observe behavior changes.

## Suggested Next Improvements

- Add package declarations (for better project organization).
- Fix spelling of `multi_dimentioanl_array.java` to `multi_dimensional_array.java`.
- Add a dedicated 3D array example (placeholder exists in current file).
- Create JUnit tests for calculation methods in `Calculator`.
