# Petri Lab: Grow Your First Colony

## 1. Description

Petri Lab is a Java program that simulates the life of microbes inside a Petri dish. Microbes can eat, consume energy, reproduce and die. The PetriDish class stores microbes in an array and manages the simulation through ticks. The program demonstrates basic object-oriented programming concepts such as encapsulation, constructors, methods and arrays.

## 2. How to Compile and Run

Requirements: Java 17 or newer.

Compile the project:

```bash
javac -d out src/*.java
```

Run the simulation:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out PetriTests
```

## 3. Screenshots

### Main Output

![Main output](docs/screenshots/main.png)

### PetriTests Output

![Test output](docs/screenshots/tests.png)

## 4. OOP Questions

### Why are there no setters for species, energy and generation?

There are no setters for these fields because they should not be changed directly from outside the Microbe class. Species and generation are established during creation and reproduction. Energy changes through specific methods such as eat(), live() and divide(). This protects the internal state of the object.

### Why does tick() save before = count?

The variable before stores the number of microbes before the simulation step. This prevents newly created daughter microbes from participating in the same tick. They start living and dividing from the next tick.

### One bug and how it was fixed

[Describe one actual bug you encountered while developing the project and explain how you fixed it.]

## 5. AI Use

ChatGPT was used to explain Java concepts, clarify assignment requirements, review code and help identify possible errors. AI assistance was used while working on Microbe.java, PetriDish.java, Main.java and PetriTests.java. The code was reviewed and tested in IntelliJ IDEA.