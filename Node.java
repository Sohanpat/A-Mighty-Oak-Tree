public class Node {
    private Squirrel data;
    public Node left;
    public Node right;

    Node(Squirrel data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public Squirrel getData() {
        return this.data;
    }

    // Attach a new node as the left child
    public void setLeft(Node node) {
        this.left = node;
    }

    // Attach a new node as the right child
    public void setRight(Node node) {
        this.right = node;
    }

    public Node getLeft() {
        return this.left;
    }

    public Node getRight() {
        return this.right;
    }
}