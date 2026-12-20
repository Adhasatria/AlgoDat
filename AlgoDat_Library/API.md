# API Documentation

Dokumentasi API implementasi library AlgoDat.

## Struktur Package

| Package | Class utama |
|---|---|
| `LinkedList` | `Linkedlist`, `Node` |
| `Queue` | `Queue` |
| `Stack` | `Stack`, `InfixToPostfix` |
| `Tree` | `BinarySearchTree`, `TreeNode` |
| `Graph` | `Graph`, `NeighborList`, `VertexNode`, `Edge` |
| `Sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `ShellSort`, `QuickSort` |

## `LinkedList.Linkedlist`

```java
abstract public class Linkedlist
```

Menyimpan linked list sebagai node head dan tail.

| Signature | Akses | Perilaku |
|---|---|---|
| `public void insertValue(String data)` | Public | Menambah node di tail |
| `public boolean isEmpty()` | Public | Mengecek `head == null` |
| `public void display()` | Public | Menulis list ke `System.out` |
| `public String getJenis()` | Public | Mengembalikan `"Thing"` |
| `protected String getFirstValue()` | Protected | Membaca head |
| `protected String removeFirstValue()` | Protected | Menghapus head |
| `protected String getLastValue()` | Protected | Membaca tail |
| `protected String removeLastValue()` | Protected | Menghapus tail |

Pembacaan atau penghapusan pada list kosong melempar `IllegalStateException`.

`Car` dan `Band` merupakan kelas contoh di `examples.linkedlist` yang mengoverride `getJenis()`.

## `Queue.Queue`

```java
public class Queue extends Linkedlist
```

| Signature | Perilaku |
|---|---|
| `public void enqueue(String value)` | Memanggil `insertValue(value)` |
| `public String dequeue()` | Menghapus dan mengembalikan head |
| `public String peek()` | Membaca head |

`dequeue()` dan `peek()` memvalidasi state kosong dan melempar `IllegalStateException("Queue is empty")`.

## `Stack.Stack`

```java
public class Stack extends Linkedlist
```

| Signature | Perilaku |
|---|---|
| `public void push(String value)` | Memanggil `insertValue(value)` |
| `public String pop()` | Menghapus dan mengembalikan tail |
| `public String peek()` | Membaca tail |

`pop()` dan `peek()` memvalidasi state kosong dan melempar `IllegalStateException("Stack is empty")`.

## `Stack.InfixToPostfix`

```java
public static String convert(String infix)
```

Parameter:

| Parameter | Constraint |
|---|---|
| `infix` | Tidak boleh `null` atau hanya whitespace |

Token:

- Operand: character huruf, angka, atau underscore.
- Operator: `+`, `-`, `*`, `/`, `%`, `^`.
- Kurung: `(` dan `)`.

Precedence:

| Operator | Precedence |
|---|---|
| `+`, `-` | 1 |
| `*`, `/`, `%` | 2 |
| `^` | 3 |

Error:

| Kondisi | Exception |
|---|---|
| Input `null` atau kosong | `IllegalArgumentException` |
| Operand atau operator hilang | `IllegalArgumentException` |
| Character tidak dikenal | `IllegalArgumentException` |
| Kurung tidak berpasangan | `IllegalArgumentException` |

## `Tree.BinarySearchTree`

```java
public class BinarySearchTree
```

| Signature | Perilaku |
|---|---|
| `public void insert(int value)` | Menyisipkan nilai ke posisi BST |
| `public List<Integer> inOrderTraversal()` | Mengembalikan traversal kiri-node-kanan |
| `public List<Integer> postOrderTraversal()` | Mengembalikan traversal kiri-kanan-node |

Nilai yang sama tidak disisipkan karena method insert hanya menambah node pada cabang `value < node.value` atau `value > node.value`.

## `Graph.Graph`

```java
public class Graph
```

| Signature | Perilaku |
|---|---|
| `public void addVertex(String vertex)` | Menambah atau mengabaikan vertex duplikat |
| `public void addEdge(String from, String to)` | Menambah edge undirected dengan bobot default `1` |
| `public void addEdge(String from, String to, int weight)` | Menambah atau memperbarui edge undirected berbobot |
| `public void removeEdge(String from, String to)` | Menghapus referensi edge dua arah |
| `public void removeVertex(String vertex)` | Menghapus vertex dan referensi pada seluruh neighbor |
| `public void bfs(String start)` | Menjalankan BFS dengan `Queue` |
| `public void dfs(String start)` | Menjalankan DFS dengan `Stack` |
| `public void prim(String start)` | Menjalankan MST dengan algoritma Prim |
| `public void kruskal()` | Menjalankan MST dengan algoritma Kruskal (Union-Find) |
| `public void printGraph()` | Menulis adjacency list |

Vertex traversal tidak ditemukan ditangani melalui pesan pada `System.out`; method tidak melempar exception.

## `Graph.NeighborList`

```java
public class NeighborList extends Linkedlist
```

| Signature | Perilaku |
|---|---|
| `public int size()` | Mengembalikan jumlah neighbor |
| `public boolean contains(String target)` | Mengecek keberadaan neighbor |
| `public void add(String neighbor)` | Menambah neighbor unik |
| `public boolean remove(String target)` | Menghapus neighbor |
| `public String[] toArray()` | Mengembalikan seluruh neighbor sebagai array |

## Sorting

Semua method menerima `int[]`, bersifat `public static`, dan mengubah array input.

| Signature | Implementasi |
|---|---|
| `BubbleSort.bubbleSort(int[] unsorted)` | Adjacent comparison |
| `SelectionSort.selectionSort(int[] unsorted)` | Minimum selection |
| `InsertionSort.insertionSort(int[] unsorted)` | Sorted prefix insertion |
| `MergeSort.mergeSort(int[] unsorted)` | Divide-and-conquer dan temporary array |
| `ShellSort.shellSort(int[] unsorted)` | Gap insertion dengan gap dibagi dua |
| `QuickSort.quickSort(int[] unsorted)` | Partition pivot terakhir |

Validasi array `null` tidak diimplementasikan. Pemanggilan sorting pada `null` dapat menghasilkan `NullPointerException` atau perilaku internal yang tidak terdefinisi.
