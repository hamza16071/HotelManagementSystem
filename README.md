# Hotel Management System (Java – OOP)

## Project Overview
This project implements a Hotel Management System based on a UML class diagram.
It demonstrates Object-Oriented Programming principles including encapsulation,
inheritance, polymorphism, defensive programming, and unit testing.

## Features
- Hotel chain management
- Multiple hotels and rooms
- Guest room assignment
- Reservation handling
- Prevention of invalid states
- Unit testing using JUnit

## Technologies Used
- Java (JDK 17)
- JUnit Platform Console Standalone

## Project Structure
- domain/ → Core business logic
- valueobjects/ → Immutable value objects
- test/ → JUnit test cases

## How to Compile
```bash
cd src
javac -cp "../lib/junit.jar" domain/*.java valueobjects/*.java test/*.java
## How to Run Tests
java -jar ../lib/junit.jar --class-path . --scan-class-path
