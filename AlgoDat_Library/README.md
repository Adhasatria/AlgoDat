# AlgoDat Library

Library implementasi struktur data dan algoritma dalam Java untuk tugas Algoritma & Struktur Data.

## Struktur Library

```text
AlgoDat_Library/
├── LinkedList/
├── Queue/
├── Stack/
├── Tree/
├── Graph/
├── Sorting/
└── examples/
    ├── linkedlist/
    ├── queue/
    ├── stack/
    ├── tree/
    └── graph/
```

Setiap folder merupakan package Java tersendiri.

| Package | Implementasi |
|---|---|
| `LinkedList` | Singly linked list dan node |
| `Queue` | FIFO queue berbasis linked list |
| `Stack` | LIFO stack dan konversi infix ke postfix |
| `Tree` | Binary Search Tree |
| `Graph` | Undirected adjacency list, BFS, dan DFS |
| `Sorting` | Bubble, Selection, Insertion, Merge, Shell, dan Quick Sort |

## Rancangan Implementasi

- `LinkedList.Linkedlist` menyimpan referensi `head` dan `tail`.
- `Queue.Queue` mewarisi `Linkedlist` dan menggunakan operasi head/tail untuk FIFO.
- `Stack.Stack` mewarisi `Linkedlist` dan menggunakan operasi tail untuk LIFO.
- `Stack.InfixToPostfix` menggunakan `Stack` untuk memproses operator dan tanda kurung.
- `Graph.Graph` menyimpan vertex dalam linked list dan neighbor dalam `NeighborList`.
- `Graph` menggunakan `Queue.Queue` untuk BFS dan `Stack.Stack` untuk DFS.
- `Tree.BinarySearchTree` menyimpan node rekursif pada `TreeNode`.
- Semua sorting menerima `int[]` dan mengubah array secara in-place, kecuali mekanisme temporary array pada Merge Sort.

## Prasyarat

- Java Development Kit (JDK)
- Terminal atau command prompt
- Folder library dijalankan sebagai source dari directory root project

Periksa instalasi JDK:

```powershell
java -version
javac -version
```

## Penggunaan Library

Library digunakan dengan mengimpor package Java dari project yang membuka kelas library sebagai source folder.

Aturan package berikut harus dipenuhi:

```text
LinkedList.Linkedlist
Queue.Queue
Stack.Stack
Stack.InfixToPostfix
Tree.BinarySearchTree
Graph.Graph
Sorting.<NamaSort>
```

Jalankan semua perintah kompilasi dan eksekusi dari folder root yang memuat paket `LinkedList`, `Queue`, `Stack`, `Tree`, `Graph`, dan `Sorting`.

### Kompilasi Library

```powershell
javac LinkedList\*.java
javac Queue\*.java
javac Stack\*.java
javac Tree\*.java
javac Graph\*.java
javac Sorting\*.java
```

Kompilasi seluruh library sekaligus:

```powershell
javac LinkedList\*.java Queue\*.java Stack\*.java Tree\*.java Graph\*.java Sorting\*.java
```

### Pembuatan JAR

```powershell
mkdir bin
javac -d bin LinkedList\*.java Queue\*.java Stack\*.java Tree\*.java Graph\*.java Sorting\*.java
jar --create --file algodat.jar -C bin .
```

JAR dapat dimasukkan ke classpath project Java yang menggunakan library.

```powershell
javac -cp algodat.jar <NamaFile.java>
java -cp ".;algodat.jar" <NamaClass>
```

Pada Linux/macOS, pemisah classpath menggunakan `:`:

```bash
javac -cp algodat.jar <NamaFile.java>
java -cp ".:algodat.jar" <NamaClass>
```

## API Library

### Linked List

Package: `LinkedList`

| Anggota | Bentuk | Keterangan |
|---|---|---|
| `Linkedlist` | `abstract class` | Penyimpan node head dan tail |
| `insertValue(String)` | `void` | Menambah nilai di tail |
| `isEmpty()` | `boolean` | Mengecek state kosong |
| `display()` | `void` | Menulis daftar ke output |
| `getFirstValue()` | `protected String` | Mengambil nilai head |
| `removeFirstValue()` | `protected String` | Menghapus nilai head |
| `getLastValue()` | `protected String` | Mengambil nilai tail |
| `removeLastValue()` | `protected String` | Menghapus nilai tail |

`Car` dan `Band` merupakan kelas contoh yang mengoverride `getJenis()` dan berada di package `examples.linkedlist`.

### Queue

Package: `Queue`

| Anggota | Bentuk | Keterangan |
|---|---|---|
| `enqueue(String)` | `void` | Menambah elemen ke belakang queue |
| `dequeue()` | `String` | Menghapus elemen depan |
| `peek()` | `String` | Membaca elemen depan |
| `isEmpty()` | `boolean` | Mengecek queue kosong |

`dequeue()` dan `peek()` melempar `IllegalStateException` jika queue kosong.

### Stack

Package: `Stack`

| Anggota | Bentuk | Keterangan |
|---|---|---|
| `push(String)` | `void` | Menambah elemen ke atas stack |
| `pop()` | `String` | Menghapus elemen atas |
| `peek()` | `String` | Membaca elemen atas |
| `isEmpty()` | `boolean` | Mengecek stack kosong |

`pop()` dan `peek()` melempar `IllegalStateException` jika stack kosong.

### Infix to Postfix

Package: `Stack`

| Anggota | Bentuk | Keterangan |
|---|---|---|
| `convert(String)` | `public static String` | Mengubah infix menjadi postfix |

Character operand yang didukung adalah huruf, angka, dan underscore. Operator yang didukung adalah `+`, `-`, `*`, `/`, `%`, dan `^`. Metode melempar `IllegalArgumentException` untuk ekspresi kosong, tidak lengkap, karakter tidak dikenal, dan tanda kurung tidak berpasangan.

### Binary Search Tree

Package: `Tree`

| Anggota | Bentuk | Keterangan |
|---|---|---|
| `insert(int)` | `void` | Menambah nilai; duplikat diabaikan |
| `inOrderTraversal()` | `List<Integer>` | Traversal kiri-node-kanan |
| `postOrderTraversal()` | `List<Integer>` | Traversal kiri-kanan-node |

### Graph

Package: `Graph`

| Anggota | Bentuk | Keterangan |
|---|---|---|
| `addVertex(String)` | `void` | Menambah vertex unik |
| `addEdge(String, String)` | `void` | Menambah edge undirected |
| `removeEdge(String, String)` | `void` | Menghapus edge |
| `removeVertex(String)` | `void` | Menghapus vertex dan referensi neighbor |
| `bfs(String)` | `void` | Menjalankan Breadth-First Search |
| `dfs(String)` | `void` | Menjalankan Depth-First Search |
| `printGraph()` | `void` | Menulis adjacency list |

### Sorting

Package: `Sorting`

| Kelas | Method |
|---|---|
| `BubbleSort` | `bubbleSort(int[])` |
| `SelectionSort` | `selectionSort(int[])` |
| `InsertionSort` | `insertionSort(int[])` |
| `MergeSort` | `mergeSort(int[])` |
| `ShellSort` | `shellSort(int[])` |
| `QuickSort` | `quickSort(int[])` |

Semua method bersifat `public static` dan mengubah array yang diterima.

Detail kompleksitas dan karakteristik tersedia di [Sorting/README.md](Sorting/README.md).

## Pengujian Library

Library belum menggunakan framework JUnit. Pengujian dilakukan melalui class `Main` pada setiap modul dan perbandingan output yang dihasilkan.

Kompilasi seluruh source:

```powershell
javac LinkedList\*.java Queue\*.java Stack\*.java Tree\*.java Graph\*.java Sorting\*.java
```

| Modul | Skenario Pengujian | Hasil yang Diverifikasi |
|---|---|---|
| Queue | dequeue pada queue berisi dan kosong | FIFO serta `IllegalStateException` |
| Stack | pop pada stack berisi dan kosong | LIFO serta `IllegalStateException` |
| InfixToPostfix | precedence, kurung, invalid, serta right-associative | Postfix atau `IllegalArgumentException` |
| Tree | insert duplikat, in-order, post-order | Nilai unik dan urutan traversal |
| Graph | add/remove, BFS, DFS | Vertex dan edge yang tersimpan serta urutan traversal |
| Sorting | array acak, duplikat, terurut, terbalik, kosong | Nilai array terurut menaik |

API lengkap tersedia di [API.md](API.md).
