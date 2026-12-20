package Graph;

import Queue.Queue;
import Stack.Stack;

public class Graph {
    private VertexNode head = null;
    private VertexNode tail = null;
    private int vertexCount = 0;
    private Edge edgeHead = null;
    private int edgeCount = 0;

    public void addVertex(String vertex) {
        if (findVertex(vertex) != null) {
            return;
        }

        VertexNode newNode = new VertexNode(vertex);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        vertexCount++;
    }

    public void addEdge(String from, String to) {
        addEdge(from, to, 1);
    }

    public void addEdge(String from, String to, int weight) {
        addVertex(from);
        addVertex(to);

        findVertex(from).neighbors.add(to);
        if (!from.equals(to)) {
            findVertex(to).neighbors.add(from);
        }

        Edge existing = findEdge(from, to);
        if (existing != null) {
            existing.weight = weight;
            return;
        }

        Edge newEdge = new Edge(from, to, weight);
        newEdge.next = edgeHead;
        edgeHead = newEdge;
        edgeCount++;
    }

    public void removeEdge(String from, String to) {
        VertexNode fromNode = findVertex(from);
        if (fromNode != null) {
            fromNode.neighbors.remove(to);
        }

        VertexNode toNode = findVertex(to);
        if (toNode != null) {
            toNode.neighbors.remove(from);
        }

        removeEdgeRecord(from, to);
    }

    public void removeVertex(String vertex) {
        if (head == null || vertex == null) {
            return;
        }

        VertexNode prev = null;
        VertexNode current = head;

        while (current != null) {
            if (current.name.equals(vertex)) {
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
                if (current == tail) {
                    tail = prev;
                }
                vertexCount--;
                break;
            }
            prev = current;
            current = current.next;
        }

        VertexNode node = head;
        while (node != null) {
            node.neighbors.remove(vertex);
            node = node.next;
        }

        removeEdgesByVertex(vertex);
    }

    public void bfs(String start) {
        if (findVertex(start) == null) {
            System.out.println("Vertex tidak ditemukan: " + start);
            return;
        }

        String[] vertices = getVertexNames();
        boolean[] visited = new boolean[vertexCount];
        Queue queue = new Queue();

        visited[indexOf(vertices, start)] = true;
        queue.enqueue(start);

        while (!queue.isEmpty()) {
            String current = queue.dequeue();
            System.out.print(current + " ");

            String[] neighbors = findVertex(current).neighbors.toArray();
            for (int i = 0; i < neighbors.length; i++) {
                int idx = indexOf(vertices, neighbors[i]);
                if (!visited[idx]) {
                    visited[idx] = true;
                    queue.enqueue(neighbors[i]);
                }
            }
        }
        System.out.println();
    }

    public void dfs(String start) {
        if (findVertex(start) == null) {
            System.out.println("Vertex tidak ditemukan: " + start);
            return;
        }

        String[] vertices = getVertexNames();
        boolean[] visited = new boolean[vertexCount];
        Stack stack = new Stack();

        stack.push(start);

        while (!stack.isEmpty()) {
            String current = stack.pop();
            int currentIdx = indexOf(vertices, current);
            if (visited[currentIdx]) {
                continue;
            }

            visited[currentIdx] = true;
            System.out.print(current + " ");

            String[] neighbors = findVertex(current).neighbors.toArray();
            for (int i = neighbors.length - 1; i >= 0; i--) {
                int idx = indexOf(vertices, neighbors[i]);
                if (!visited[idx]) {
                    stack.push(neighbors[i]);
                }
            }
        }
        System.out.println();
    }

    public void prim(String start) {
        if (findVertex(start) == null) {
            System.out.println("Vertex tidak ditemukan: " + start);
            return;
        }

        String[] vertices = getVertexNames();
        boolean[] visited = new boolean[vertexCount];
        visited[indexOf(vertices, start)] = true;

        int totalWeight = 0;
        int edgesUsed = 0;

        while (edgesUsed < vertexCount - 1) {
            Edge minEdge = null;
            String fromVertex = null;
            String toVertex = null;

            Edge current = edgeHead;
            while (current != null) {
                int u = indexOf(vertices, current.from);
                int v = indexOf(vertices, current.to);

                if (u != -1 && v != -1 && visited[u] != visited[v]) {
                    if (minEdge == null || current.weight < minEdge.weight) {
                        minEdge = current;
                        if (visited[u]) {
                            fromVertex = current.from;
                            toVertex = current.to;
                        } else {
                            fromVertex = current.to;
                            toVertex = current.from;
                        }
                    }
                }
                current = current.next;
            }

            if (minEdge == null) {
                break;
            }

            visited[indexOf(vertices, toVertex)] = true;
            System.out.println(fromVertex + " - " + toVertex + " (" + minEdge.weight + ")");
            totalWeight += minEdge.weight;
            edgesUsed++;
        }

        System.out.println("Total bobot: " + totalWeight);
    }

    public void kruskal() {
        if (vertexCount == 0) {
            System.out.println("Graph kosong.");
            return;
        }

        String[] vertices = getVertexNames();
        Edge[] edges = getEdgeArray();
        sortEdgesByWeight(edges);

        int[] parent = new int[vertexCount];
        for (int i = 0; i < vertexCount; i++) {
            parent[i] = i;
        }

        int totalWeight = 0;
        int edgesUsed = 0;

        for (int i = 0; i < edges.length && edgesUsed < vertexCount - 1; i++) {
            Edge edge = edges[i];
            int u = indexOf(vertices, edge.from);
            int v = indexOf(vertices, edge.to);

            int rootU = findRoot(parent, u);
            int rootV = findRoot(parent, v);

            if (rootU != rootV) {
                parent[rootU] = rootV;
                System.out.println(edge.from + " - " + edge.to + " (" + edge.weight + ")");
                totalWeight += edge.weight;
                edgesUsed++;
            }
        }

        System.out.println("Total bobot: " + totalWeight);
    }

    public void printGraph() {
        VertexNode current = head;
        while (current != null) {
            System.out.print(current.name + " -> ");
            current.neighbors.display();
            System.out.println();
            current = current.next;
        }
    }

    private VertexNode findVertex(String name) {
        VertexNode current = head;
        while (current != null) {
            if (current.name.equals(name)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    private String[] getVertexNames() {
        String[] names = new String[vertexCount];
        VertexNode current = head;
        int i = 0;
        while (current != null) {
            names[i++] = current.name;
            current = current.next;
        }
        return names;
    }

    private int indexOf(String[] array, String target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    private Edge findEdge(String from, String to) {
        Edge current = edgeHead;
        while (current != null) {
            boolean match = (current.from.equals(from) && current.to.equals(to))
                    || (current.from.equals(to) && current.to.equals(from));
            if (match) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    private void removeEdgeRecord(String from, String to) {
        Edge prev = null;
        Edge current = edgeHead;
        while (current != null) {
            boolean match = (current.from.equals(from) && current.to.equals(to))
                    || (current.from.equals(to) && current.to.equals(from));
            if (match) {
                if (prev == null) {
                    edgeHead = current.next;
                } else {
                    prev.next = current.next;
                }
                edgeCount--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    private void removeEdgesByVertex(String vertex) {
        Edge prev = null;
        Edge current = edgeHead;
        while (current != null) {
            if (current.from.equals(vertex) || current.to.equals(vertex)) {
                if (prev == null) {
                    edgeHead = current.next;
                } else {
                    prev.next = current.next;
                }
                edgeCount--;
                current = (prev == null) ? edgeHead : prev.next;
            } else {
                prev = current;
                current = current.next;
            }
        }
    }

    private Edge[] getEdgeArray() {
        Edge[] edges = new Edge[edgeCount];
        Edge current = edgeHead;
        int i = 0;
        while (current != null) {
            edges[i++] = current;
            current = current.next;
        }
        return edges;
    }

    private void sortEdgesByWeight(Edge[] edges) {
        for (int i = 1; i < edges.length; i++) {
            Edge key = edges[i];
            int j = i - 1;
            while (j >= 0 && edges[j].weight > key.weight) {
                edges[j + 1] = edges[j];
                j--;
            }
            edges[j + 1] = key;
        }
    }

    private int findRoot(int[] parent, int index) {
        if (parent[index] != index) {
            parent[index] = findRoot(parent, parent[index]);
        }
        return parent[index];
    }
}
