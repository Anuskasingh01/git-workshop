class Node {
    int key;
    Node left, right;

    public Node(int item) {
        key = item;
        left = right = null;
    }
}

public class BinarySearchTree {
    Node root;

    BinarySearchTree() { root = null; }

    // Insertion: Adds a new key to the tree
    void insert(int key) { root = insertRec(root, key); }

    private Node insertRec(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }
        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);
        return root;
    }

    // Searching: Checks if a key exists in the tree
    boolean search(int key) { return searchRec(root, key) != null; }

    private Node searchRec(Node root, int key) {
        if (root == null || root.key == key) return root;
        if (root.key < key) return searchRec(root.right, key);
        return searchRec(root.left, key);
    }

    // In-order Traversal: Left -> Root -> Right
    void inorder() { inorderRec(root); }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.key + " ");
            inorderRec(root.right);
        }
    }

    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        tree.insert(50);
        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(70);
        tree.insert(60);
        tree.insert(80);

        System.out.println("Inorder traversal (sorted):");
        tree.inorder(); // Output: 20 30 40 50 60 70 80

        System.out.println("\nSearch for 40: " + tree.search(40));
    }
}
