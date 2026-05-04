public class Main {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // Create squirrel objects
        Squirrel s1 = new Squirrel("Acorn");
        Squirrel s2 = new Squirrel("Hazel");
        Squirrel s3 = new Squirrel("Walnut");
        Squirrel s4 = new Squirrel("Chestnut");
        Squirrel s5 = new Squirrel("Pecan");

        // Set root
        tree.setRoot(s1);
        Node root = tree.getRoot();

        // Attach left and right children to root
        root.setLeft(new Node(s2));
        root.setRight(new Node(s3));

        // Attach children to left subtree
        root.getLeft().setLeft(new Node(s4));
        root.getLeft().setRight(new Node(s5));

        // Traverse from root
        System.out.println("Pre-order traversal:");
        tree.traverse(root);
    }
}