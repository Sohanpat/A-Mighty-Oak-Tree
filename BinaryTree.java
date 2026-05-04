public class BinaryTree {
    private Node root;

    BinaryTree() {
        this.root = null;
    }

    // Set the root node
    public void setRoot(Squirrel squirrel) {
        this.root = new Node(squirrel);
    }

    public Node getRoot() {
        return this.root;
    }

    // Traverse the tree using pre-order: root -> left -> right
    public void traverse(Node node) {
        if (node == null) return;

        // Visit current node
        System.out.println("[" + node.getData().getName() + "]");

        // Move to left child
        traverse(node.getLeft());

        // Move to right child
        traverse(node.getRight());
    }
}