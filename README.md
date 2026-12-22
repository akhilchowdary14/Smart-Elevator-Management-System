# Smart Elevator Management System (M4 – Case Study 4)

A Java 17+ educational project demonstrating state machines, behavioural design patterns,
functional interfaces, events, and Java Streams.

## Requirements
- JDK 17 or later
- A terminal (or IntelliJ IDEA / Eclipse / VS Code)

## Project structure
```text
src/
  q1/BooleanStateAnalysis.java
  q2/ElevatorControlDemo.java
  q3/ObserverDemo.java
  q4/CommandChainFunctionalDemo.java
  q5/StreamsDemo.java
```

## Compile and run
Run these commands from the project root:

```bash
javac -d out src/q1/BooleanStateAnalysis.java
java -cp out q1.BooleanStateAnalysis

javac -d out src/q2/ElevatorControlDemo.java
java -cp out q2.ElevatorControlDemo

javac -d out src/q3/ObserverDemo.java
java -cp out q3.ObserverDemo

javac -d out src/q4/CommandChainFunctionalDemo.java
java -cp out q4.CommandChainFunctionalDemo

javac -d out src/q5/StreamsDemo.java
java -cp out q5.StreamsDemo
```

Each question is self-contained and can be compiled independently.

## Question-wise overview

| Question | Concepts |
|---|---|
| Q1 | Four Boolean flags, 16 combinations, valid/invalid states, state transitions |
| Q2 | Strategy, Template Method, sealed classes and switch |
| Q3 | Observer pattern and event-publishing decisions |
| Q4 | Command, Chain of Responsibility, Predicate, Function, Consumer, Supplier |
| Q5 | Streams, laziness, single-use, parallel-stream concurrency |

## Design notes
- A moving elevator must have its doors closed.
- Emergency and maintenance are treated as exclusive operating modes in the simplified model.
- The transition model is illustrative. A real elevator requires certified safety hardware,
  interlocks, fault handling, and a safety controller independent of ordinary application code.
- `parallelStream()` is demonstrated only for independent data processing. It must not be
  used as the control mechanism for physical elevator movement or safety-critical event order.
