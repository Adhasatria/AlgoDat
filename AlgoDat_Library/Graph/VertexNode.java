package Graph;

class VertexNode {
    String name;
    NeighborList neighbors;
    VertexNode next;

    VertexNode(String name) {
        this.name = name;
        this.neighbors = new NeighborList();
        this.next = null;
    }
}
