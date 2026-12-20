# AlgoDat Library

Java implementations of data structures and algorithms for the Algorithms and Data Structures course.

## Library Structure

```text
AlgoDat_Library/
├── LinkedList/
├── Queue/
├── Stack/
├── Tree/
├── Graph/
├── Sorting/
├── bin/
└── examples/
    ├── linkedlist/
    ├── queue/
    ├── stack/
    ├── tree/
    └── graph/
```

Each folder is a separate Java package.

| Package | Implementations |
|---|---|
| `LinkedList` | Singly linked list and nodes |
| `Queue` | Linked-list-based FIFO queue |
| `Stack` | LIFO stack and infix-to-postfix conversion |
| `Tree` | Binary search tree |
| `Graph` | Undirected adjacency list, BFS, DFS, Prim, and Kruskal |
| `Sorting` | Bubble, selection, insertion, merge, shell, and quick sort |

## Implementation Overview

- `LinkedList.Linkedlist` stores `head` and `tail` references.
- `Queue.Queue` extends `Linkedlist` and provides FIFO behavior.
- `Stack.Stack` extends `Linkedlist` and provides LIFO behavior.
- `Stack.InfixToPostfix` uses `Stack` to process operators and parentheses.
- `Graph.Graph` stores vertices in a linked list and neighbors in `NeighborList`.
- `Graph` uses `Queue.Queue` for BFS and `Stack.Stack` for DFS.
- `Tree.BinarySearchTree` stores recursive nodes in `TreeNode`.
- All sorting methods accept `int[]` and modify the array in place, except merge sort uses a temporary array internally.

## Prerequisites

- Java Development Kit (JDK)
- A terminal or command prompt

Check the JDK installation:

```powershell
java -version
javac -version
```

## Using the Library

Import the Java package into a project that includes the library classes as source files.

Use these package-qualified class names:

```text
LinkedList.Linkedlist
Queue.Queue
Stack.Stack
Stack.InfixToPostfix
Tree.BinarySearchTree
Graph.Graph
Sorting.<SortName>
```

Run compilation and execution commands from the directory that contains the `LinkedList`, `Queue`, `Stack`, `Tree`, `Graph`, and `Sorting` packages.

### Compile the Library

```powershell
javac LinkedList\*.java
javac Queue\*.java
javac Stack\*.java
javac Tree\*.java
javac Graph\*.java
javac Sorting\*.java
```

Compile the entire library in one command:

```powershell
javac LinkedList\*.java Queue\*.java Stack\*.java Tree\*.java Graph\*.java Sorting\*.java
```

### Create a JAR

To build a JAR from the source files:

```powershell
mkdir bin
javac -d bin LinkedList\*.java Queue\*.java Stack\*.java Tree\*.java Graph\*.java Sorting\*.java
jar --create --file algodat.jar -C bin .
```

### Use the supplied JAR

The repository includes `AlgoDat_Library.jar`. Use it as a dependency in your Java application; the JAR is a library and does not run by itself.

1. Create a `lib` folder in your Java project and copy `AlgoDat_Library.jar` into it.
2. Import the library class you want to use. For example, create `Main.java`:

```java
import Queue.Queue;

public class Main {
    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.enqueue("First");
        queue.enqueue("Second");

        System.out.println(queue.dequeue()); // First
    }
}
```

3. Compile your application with the JAR on the classpath. Run these commands from your project directory:

On Windows (PowerShell or Command Prompt):

```powershell
javac -cp "lib\AlgoDat_Library.jar" Main.java
java -cp ".;lib\AlgoDat_Library.jar" Main
```

On Linux or macOS, use `:` instead of `;` as the classpath separator:

```bash
javac -cp "lib/AlgoDat_Library.jar" Main.java
java -cp ".:lib/AlgoDat_Library.jar" Main
```

For a class declared in a package, include its package path when launching it. For example, if `Main.java` declares `package app;`, run `java -cp ".;lib\AlgoDat_Library.jar" app.Main` on Windows.

## Library API

### Linked List

Package: `LinkedList`

| Member | Type | Description |
|---|---|---|
| `Linkedlist` | `abstract class` | Stores the head and tail nodes |
| `insertValue(String)` | `void` | Adds a value at the tail |
| `isEmpty()` | `boolean` | Checks whether the list is empty |
| `display()` | `void` | Writes the list to standard output |
| `getFirstValue()` | `protected String` | Gets the head value |
| `removeFirstValue()` | `protected String` | Removes the head value |
| `getLastValue()` | `protected String` | Gets the tail value |
| `removeLastValue()` | `protected String` | Removes the tail value |

`Car` and `Band` are example classes that override `getJenis()` in the `examples.linkedlist` package.

### Queue

Package: `Queue`

| Member | Type | Description |
|---|---|---|
| `enqueue(String)` | `void` | Adds an element to the back |
| `dequeue()` | `String` | Removes and returns the front element |
| `peek()` | `String` | Returns the front element |
| `isEmpty()` | `boolean` | Checks whether the queue is empty |

`dequeue()` and `peek()` throw `IllegalStateException` when the queue is empty.

### Stack

Package: `Stack`

| Member | Type | Description |
|---|---|---|
| `push(String)` | `void` | Adds an element to the top |
| `pop()` | `String` | Removes and returns the top element |
| `peek()` | `String` | Returns the top element |
| `isEmpty()` | `boolean` | Checks whether the stack is empty |

`pop()` and `peek()` throw `IllegalStateException` when the stack is empty.

### Infix to Postfix

Package: `Stack`

| Member | Type | Description |
|---|---|---|
| `convert(String)` | `public static String` | Converts infix notation to postfix notation |

Supported operands are letters, digits, and underscores. Supported operators are `+`, `-`, `*`, `/`, `%`, and `^`. The method throws `IllegalArgumentException` for empty or incomplete expressions, unknown characters, and unmatched parentheses.

### Binary Search Tree

Package: `Tree`

| Member | Type | Description |
|---|---|---|
| `insert(int)` | `void` | Adds a value; duplicate values are ignored |
| `inOrderTraversal()` | `List<Integer>` | Left-node-right traversal |
| `postOrderTraversal()` | `List<Integer>` | Left-right-node traversal |

### Graph

Package: `Graph`

| Member | Type | Description |
|---|---|---|
| `addVertex(String)` | `void` | Adds a unique vertex |
| `addEdge(String, String)` | `void` | Adds an undirected edge (default weight `1`) |
| `addEdge(String, String, int)` | `void` | Adds or updates a weighted undirected edge |
| `removeEdge(String, String)` | `void` | Removes an edge |
| `removeVertex(String)` | `void` | Removes a vertex and all neighbor references |
| `bfs(String)` | `void` | Runs breadth-first search |
| `dfs(String)` | `void` | Runs depth-first search |
| `prim(String)` | `void` | Runs Prim's minimum spanning tree algorithm |
| `kruskal()` | `void` | Runs Kruskal's minimum spanning tree algorithm |
| `printGraph()` | `void` | Writes the adjacency list |

### Sorting

Package: `Sorting`

| Class | Method |
|---|---|
| `BubbleSort` | `bubbleSort(int[])` |
| `SelectionSort` | `selectionSort(int[])` |
| `InsertionSort` | `insertionSort(int[])` |
| `MergeSort` | `mergeSort(int[])` |
| `ShellSort` | `shellSort(int[])` |
| `QuickSort` | `quickSort(int[])` |

All methods are `public static` and modify the provided array.

For complexity and algorithm characteristics, see [Sorting/README.md](Sorting/README.md).

## Library Testing

The library does not currently use a JUnit test framework. Testing is performed through the `Main` classes in each module and by comparing their output.

Compile all source files:

```powershell
javac LinkedList\*.java Queue\*.java Stack\*.java Tree\*.java Graph\*.java Sorting\*.java
```

| Module | Test Scenario | Verified Result |
|---|---|---|
| Queue | Dequeue a populated and empty queue | FIFO behavior and `IllegalStateException` |
| Stack | Pop a populated and empty stack | LIFO behavior and `IllegalStateException` |
| InfixToPostfix | Precedence, parentheses, invalid input, and right associativity | Postfix output or `IllegalArgumentException` |
| Tree | Duplicate insertions, in-order, and post-order traversal | Unique values and traversal order |
| Graph | Add/remove operations, BFS, and DFS | Stored vertices and edges and traversal order |
| Sorting | Random, duplicate, sorted, reverse-sorted, and empty arrays | Array sorted in ascending order |

The complete API is available in [API.md](API.md).
