package examples.tree;

import Tree.BinarySearchTree;

public class Main {
    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            tree.insert(value);
        }

        System.out.println("In-order: " + tree.inOrderTraversal());
        System.out.println("Post-order: " + tree.postOrderTraversal());
    }
}
