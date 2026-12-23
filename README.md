# Assignment 2: Vehicle Management System

## A. Project Overview
This project is a Java-based **Vehicle Management System** demonstrating inheritance, abstraction, composition, and aggregation in OOP.

## B. Class Hierarchy
- `Vehicle` (abstract): `brand`, `year`, `driver` (`protected`), abstract `startEngine()` and `stopEngine()`, concrete `displayInfo()` and `displayAssignedDriver()`.
- `Car`, `Motorcycle`, `Truck`: extend `Vehicle`, chain constructors via `super(brand, year)`, override `startEngine()`, `stopEngine()`, and `displayInfo()`.
- `Driver`: stores `name` and `licenseNumber`; one driver can be assigned to multiple vehicles (aggregation), while each vehicle holds a driver reference (composition).

## C. Instructions to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Program Output](docs/screenshots/output.png)

## E. Reflection
Inheritance removed duplicate fields and allowed storing all vehicles in one `Vehicle[]` array. Method overriding customized engine and info behavior per vehicle type without changing the loop in `Main`.

Using `protected` fields in `Vehicle` let subclasses access state directly while keeping encapsulation better than public fields, though deciding between `protected` and package-private defaults required care so subclasses remained clean.