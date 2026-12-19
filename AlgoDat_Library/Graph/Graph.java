package Graph;

import Queue.Queue;
import Stack.Stack;

public class Graph {
    private VertexNode head = null;
    private VertexNode tail = null;
    private int vertexCount = 0;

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
        addVertex(from);
        addVertex(to);

        findVertex(from).neighbors.add(to);
        if (!from.equals(to)) {
            findVertex(to).neighbors.add(from);
        }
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
}
