package Graph;

class Edge {
    final String from;
    final String to;
    int weight;
    Edge next;

    Edge(String from, String to, int weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
        this.next = null;
    }
}
