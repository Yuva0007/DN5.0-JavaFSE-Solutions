# Module3-Java: Core Java Exercises

A comprehensive collection of 41 Java exercises covering fundamental to advanced Java concepts. All exercises follow best practices and include detailed inline documentation.

## Overview

This module contains exercises organized into 9 categories:

### 📚 Categories

1. **Basics** (7 exercises) - Fundamental Java programs
   - HelloWorld, SimpleCalculator, EvenOrOddChecker, LeapYearChecker
   - MultiplicationTable, DataTypeDemo, TypeCasting

2. **ControlFlow** (4 exercises) - Conditional logic and loops
   - OperatorPrecedence, GradeCalculator, NumberGuessingGame, FactorialCalculator

3. **Methods** (2 exercises) - Method definition and invocation
   - MethodOverloading, RecursiveFibonacci

4. **OOP** (3 exercises) - Object-oriented programming
   - ClassAndObjectCreation, InheritanceExample, InterfaceImplementation

5. **Collections** (8 exercises) - Data structures and streams
   - ArraySumAndAverage, StringReversal, PalindromeChecker
   - ArrayListExample, HashMapExample, LambdaExpressions, StreamAPI

6. **ExceptionAndIO** (4 exercises) - Exception handling and file operations
   - TryCatchExample, CustomException, FileWriting, FileReading

7. **Advanced** (7 exercises) - Modern Java features
   - ThreadCreation, Records, PatternMatching
   - JavapInspect, DecompileClass, ReflectionExample, VirtualThreads, ExecutorServiceExample

8. **Database** (3 exercises) - JDBC operations
   - BasicJDBC, JDBCInsertUpdate, TransactionHandling

9. **Networking** (3 exercises) - Socket and HTTP communication
   - Server, Client, HTTPClientAPI

## Prerequisites

- **Java 11 or later** (Java 21+ for Records and Virtual Threads exercises)
- **Compiler**: javac
- **Optional**: 
  - SQLite JDBC driver for Database exercises
  - JSON parsing library (Jackson/Gson) for advanced HTTP examples

## How to Compile and Run

### Basic Exercises

```bash
cd Basics

# Compile
javac HelloWorld.java
java HelloWorld

# Calculator
javac SimpleCalculator.java
java SimpleCalculator
# Interactive input required

# Data types demo
javac DataTypeDemo.java
java DataTypeDemo
```

### Control Flow Exercises

```bash
cd ControlFlow

# Grade Calculator
javac GradeCalculator.java
java GradeCalculator
# Enter marks when prompted

# Number Guessing Game
javac NumberGuessingGame.java
java NumberGuessingGame
# Play the game

# Factorial Calculator
javac FactorialCalculator.java
java FactorialCalculator
# Enter a number
```

### Methods Exercises

```bash
cd Methods

# Method Overloading
javac MethodOverloading.java
java MethodOverloading

# Fibonacci
javac RecursiveFibonacci.java
java RecursiveFibonacci
# Enter n value
```

### OOP Exercises

```bash
cd OOP

# Class and Object
javac ClassAndObjectCreation.java
java ClassAndObjectCreation

# Inheritance
javac InheritanceExample.java
java InheritanceExample

# Interface Implementation
javac InterfaceImplementation.java
java InterfaceImplementation
```

### Collections Exercises

```bash
cd Collections

# ArrayList
javac ArrayListExample.java
java ArrayListExample

# HashMap
javac HashMapExample.java
java HashMapExample

# Lambda Expressions
javac LambdaExpressions.java
java LambdaExpressions

# Stream API
javac StreamAPI.java
java StreamAPI
```

### Exception and File I/O

```bash
cd ExceptionAndIO

# Try-Catch
javac TryCatchExample.java
java TryCatchExample

# File Writing
javac FileWriting.java
java FileWriting
# Type some text and 'done' to finish

# File Reading (after File Writing)
javac FileReading.java
java FileReading
```

### Advanced Exercises

```bash
cd Advanced

# Thread Creation
javac ThreadCreation.java
java ThreadCreation

# Records (Java 16+)
javac Records.java
java Records

# Pattern Matching (Java 21+)
javac PatternMatching.java
java PatternMatching

# Reflection
javac ReflectionExample.java
java ReflectionExample

# Virtual Threads (Java 21+)
javac VirtualThreads.java
java VirtualThreads

# Executor Service
javac ExecutorServiceExample.java
java ExecutorServiceExample
```

### Database Exercises

```bash
cd Database

# Download SQLite JDBC: https://github.com/xerial/sqlite-jdbc
# Place sqlite-jdbc-*.jar in the Database folder

# Basic JDBC
javac -cp sqlite-jdbc-3.43.0.0.jar BasicJDBC.java
java -cp .:sqlite-jdbc-3.43.0.0.jar BasicJDBC

# Insert and Update
javac -cp sqlite-jdbc-3.43.0.0.jar JDBCInsertUpdate.java
java -cp .:sqlite-jdbc-3.43.0.0.jar JDBCInsertUpdate

# Transactions
javac -cp sqlite-jdbc-3.43.0.0.jar TransactionHandling.java
java -cp .:sqlite-jdbc-3.43.0.0.jar TransactionHandling
```

### Networking Exercises

```bash
cd Networking

# TCP Chat - Terminal 1 (Server)
javac Server.java
java Server

# TCP Chat - Terminal 2 (Client)
javac Client.java
java Client

# HTTP Client
javac HTTPClientAPI.java
java HTTPClientAPI
```

## Key Concepts Covered

### Data Types & Variables
- Primitive types (int, double, boolean, char, etc.)
- Variable scope and lifespan
- Type casting and conversion

### Control Structures
- if-else statements
- switch expressions
- for and while loops
- Nested loops

### Methods
- Method definition and invocation
- Method overloading
- Recursion
- Parameter passing

### Object-Oriented Programming
- Class declaration and instantiation
- Encapsulation (private/public)
- Inheritance and polymorphism
- Interfaces and abstract methods
- Constructor overloading

### Collections
- Arrays and ArrayLists
- HashMaps and data structures
- Iterators and enhanced for loops
- Lambda expressions
- Stream API (filter, map, reduce)

### Exception Handling
- try-catch-finally blocks
- Custom exceptions
- Exception propagation
- Resource management (try-with-resources)

### File I/O
- Reading and writing files
- BufferedReader/BufferedWriter
- File operations and metadata
- NIO (New I/O) APIs

### Multithreading
- Thread creation and execution
- Thread lifecycle
- Executor service and thread pools
- Virtual threads (Java 21+)

### Advanced Features
- Reflection API
- Records (Java 16+)
- Pattern matching (Java 21+)
- Bytecode inspection

### Database
- JDBC connections
- SQL queries (SELECT, INSERT, UPDATE)
- PreparedStatements and parameterized queries
- Transaction management (ACID properties)

### Networking
- TCP sockets
- Client-server communication
- HTTP requests
- REST API consumption

## Exercise Details

### Exercise 1-7 (Basics)
Simple console programs demonstrating Java fundamentals.

### Exercise 8-11 (Control Flow)
Programs with complex conditional logic and repetitive operations.

### Exercise 12-13 (Methods)
Method overloading and recursion examples.

### Exercise 14-16 (Arrays & Strings)
Array operations and string manipulation.

### Exercise 17-19 (OOP)
Classes, inheritance, and interfaces.

### Exercise 20-23 (Exception Handling & I/O)
Error handling and file operations.

### Exercise 24-25 (Collections)
Dynamic collection usage (ArrayList, HashMap).

### Exercise 26 (Multithreading)
Thread creation and execution.

### Exercise 27-28 (Functional Programming)
Lambda expressions and Stream API.

### Exercise 29 (Records)
Immutable data classes (Java 16+).

### Exercise 30 (Pattern Matching)
Enhanced switch expressions (Java 21+).

### Exercise 31-33 (JDBC)
Database connectivity and transactions.

### Exercise 35 (Networking)
TCP socket programming.

### Exercise 36 (HTTP Client)
Making HTTP requests.

### Exercise 37-38 (Bytecode)
Bytecode inspection and decompilation.

### Exercise 39 (Reflection)
Dynamic class loading and method invocation.

### Exercise 40 (Virtual Threads)
Lightweight concurrency (Java 21+).

### Exercise 41 (Executor Service)
Thread pool management with Callables.

## Best Practices Demonstrated

✅ Proper naming conventions (camelCase for variables/methods)
✅ Meaningful variable names
✅ Comprehensive documentation and comments
✅ Error handling and validation
✅ Resource management (try-with-resources)
✅ SOLID principles
✅ Security considerations (SQL injection prevention)
✅ Performance optimization

## Testing

Each exercise includes a main method that can be run independently. No external testing framework is required for basic exercises. For advanced exercises, the output demonstrates the expected behavior.

## Common Compilation Issues

**Issue**: "javac: command not found"
- **Solution**: Add Java JDK bin directory to PATH environment variable

**Issue**: "Exception in thread "main" java.lang.ClassNotFoundException"
- **Solution**: Ensure classpath includes required JAR files (especially for JDBC exercises)

**Issue**: "Cannot find symbol"
- **Solution**: Verify Java version (some features require newer JDK versions)

## Further Learning Resources

- [Oracle Java Documentation](https://docs.oracle.com/javase/)
- [Java Language Specification](https://docs.oracle.com/javase/specs/)
- [StackOverflow Java Tag](https://stackoverflow.com/questions/tagged/java)
- [Java Code Conventions](https://www.oracle.com/java/technologies/)

## Notes for Instructors

- All exercises are self-contained and can be run in any order
- Exercises are designed to be progressively challenging
- Some exercises (Java 16+ features) require newer JDK versions
- Network exercises demonstrate real-world communication patterns
- Database exercises teach important ACID concepts

## License

These exercises are provided as educational materials for the Cognizant Discretionary's Full Stack Development Course.

---

**Last Updated**: May 2026
**Java Version**: 11+ (21+ recommended for advanced features)
**Total Lines of Code**: ~5000+
