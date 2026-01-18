# Hotel Management System (OOP + Unit Testing)

## Project Overview
This project implements a Hotel Management System using Java, strictly following:
- Object-Oriented Programming principles
- Clean Code practices
- Defensive Programming techniques
- Industry-standard unit testing using JUnit 5

The system models a hotel chain with hotels, rooms, guests, and reservations.

## Technologies Used
- Java (JDK 17+)
- JUnit Platform Console Standalone
- Git & GitHub

## Project Structure

# Hotel Management System (OOP + Unit Testing)

## Project Overview
This project implements a Hotel Management System using Java, strictly following:
- Object-Oriented Programming principles
- Clean Code practices
- Defensive Programming techniques
- Industry-standard unit testing using JUnit 5

The system models a hotel chain with hotels, rooms, guests, and reservations.

## Technologies Used
- Java (JDK 17+)
- JUnit Platform Console Standalone
- Git & GitHub

## Project Structure
HotelManagementSystem/
│
├── src/
│ ├── domain/
│ ├── valueobjects/
│ ├── test/
│ └── Main.java
│
├── lib/
│ └── junit.jar
│
├── .gitignore
└── README.md

## Build Instructions
Navigate to the `src` directory and compile:

```bash
javac -cp "../lib/junit.jar" valueobjects/*.java domain/*.java test/*.java

java -jar ../lib/junit.jar --class-path . --scan-class-path

 ##  Author

Hamza Yousafzai
Software Engineering