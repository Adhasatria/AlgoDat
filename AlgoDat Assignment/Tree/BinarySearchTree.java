package Tree;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree {
    private TreeNode root;

    public void insert(int value) {
        root = insert(root, value);
    }

    private TreeNode insert(TreeNode node, int value) {
        if (node == null) {
            return new TreeNode(value);
        }

        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        }

        return node;
    }

    public List<Integer> inOrderTraversal() {
        List<Integer> values = new ArrayList<>();
        inOrderTraversal(root, values);
        return values;
    }

    private void inOrderTraversal(TreeNode node, List<Integer> values) {
        if (node == null) {
            return;
        }

        inOrderTraversal(node.left, values);
        values.add(node.value);
        inOrderTraversal(node.right, values);
    }

    public List<Integer> postOrderTraversal() {
        List<Integer> values = new ArrayList<>();
        postOrderTraversal(root, values);
        return values;
    }

    private void postOrderTraversal(TreeNode node, List<Integer> values) {
        if (node == null) {
            return;
        }

        postOrderTraversal(node.left, values);
        postOrderTraversal(node.right, values);
        values.add(node.value);
    }
}
