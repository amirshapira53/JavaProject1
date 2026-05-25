# Cloud Infrastructure Management System ☁️

## Overview
This project is a Java-based simulation of a cloud datacenter infrastructure. It was developed to demonstrate core Object-Oriented Programming (OOP) principles and architectural design patterns. The system manages different types of cloud resources (Compute and Database nodes), allocating memory, toggling power states, and generating system health reports.

## Key OOP Concepts Applied
* **Abstraction & Inheritance:** Utilized an abstract parent class (`CloudResource`) to define common attributes (like ID and power state) and enforce the implementation of specific behaviors in child classes.
* **Interfaces:** Implemented a `Monitorable` interface to establish a strict contract for generating health reports across the system.
* **Polymorphism:** Managed various node types dynamically using a parent-type array (`CloudResource[]`) and enhanced for-loops, allowing seamless execution of overridden methods (`allocateMemory`, `generateHealthReport`) at runtime.
* **Encapsulation:** Protected internal object states and provided controlled access mechanisms.
* **Static Configuration:** Created a centralized utility class (`DatacenterConfig`) to manage global constants and standard operating procedures (SOP).

## Project Structure
* `Main.java` - The entry point of the application, demonstrating polymorphism and system execution.
* `CloudResource.java` - Abstract base class representing a generic datacenter node.
* `Monitorable.java` - Interface ensuring all nodes can report their health status.
* `ComputeNode.java` - Concrete class representing a server optimized for compute tasks (e.g., AI inference).
* `DatabaseNode.java` - Concrete class representing a server optimized for data storage and indexing.
* `DatacenterConfig.java` - Static utility class for datacenter-wide configurations.

## How to Run
To compile and run this project locally, ensure you have the Java Development Kit (JDK) installed, then execute the following commands in your terminal:

javac *.java
java Main

## Expected Output
Standard Operating Procedure: All nodes must be toggled ON before memory allocation.
Resource C-01 is now ON
Resource DB-01 is now ON
Allocating 32 GB RAM for compute inference tasks.
Reserving 32 GB RAM for database indexing.
Healthy
Database online
