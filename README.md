# AlgoDat (Algorithms and Data Structures)

This repository contains coursework, reports, Java library implementations, and example programs for the **Algorithms and Data Structures (AlgoDat)** course.

## Repository Structure

```text
AlgoDat
├── AlgoDat_Library/
│   ├── LinkedList/
│   ├── Queue/
│   ├── Stack/
│   ├── Tree/
│   ├── Graph/
│   ├── Sorting/
│   └── examples/
└── AlgoDat_Laporan/
    └── Laporan_MIMSE_2026.docx
```

## Library Overview

The `AlgoDat_Library` directory contains implementations and examples for:

- Singly linked lists
- FIFO queues
- LIFO stacks
- Infix-to-postfix conversion
- Binary search trees
- Graphs with breadth-first and depth-first traversal
- Bubble, selection, insertion, merge, shell, and quick sort

See [the library README](AlgoDat_Library/README.md) for setup and usage instructions, and [the API documentation](AlgoDat_Library/API.md) for available classes and methods.

## Prerequisites

- Java Development Kit (JDK)
- A terminal or command prompt

Check the Java installation:

```powershell
java -version
javac -version
```

## Compile the Library

Run these commands from `AlgoDat_Library`:

```powershell
javac LinkedList\*.java
javac Queue\*.java
javac Stack\*.java
javac Tree\*.java
javac Graph\*.java
javac Sorting\*.java
```

Compile all library packages in one command:

```powershell
javac LinkedList\*.java Queue\*.java Stack\*.java Tree\*.java Graph\*.java Sorting\*.java
```

## Create a JAR

```powershell
mkdir bin
javac -d bin LinkedList\*.java Queue\*.java Stack\*.java Tree\*.java Graph\*.java Sorting\*.java
jar --create --file algodat.jar -C bin .
```

## Run an Example

After compiling the library and an example, run the example class with the library source or JAR on the classpath.
