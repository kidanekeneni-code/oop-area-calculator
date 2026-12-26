# OOP Area Calculator

Java object-oriented programming project that calculates areas of shapes — circle, square, triangle and four-sided shapes — using classes, inheritance and custom exceptions.

## Features
- Shape classes with a shared base class
- Custom exception for negative input
- Console interface

## Tech
Java, OOP

## Run
```bash
javac -d bin src/*.java src/UserDefinedOperations/*.java
java -cp bin Main
```

By Keneni Kidane

## Interesting parts
- `RegularPolygon` — one class for pentagon, hexagon, octagon, any regular shape, using the same `Shapes` interface (polymorphism in action).
- `ShapeTest` — self-test with no framework: `javac -d bin src/*.java src/UserDefinedOperations/*.java && java -cp bin ShapeTest`
- Calculation history, triangle type detection, custom exception for negative input.
