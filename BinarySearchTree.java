public class BinarySearchTree {

    // Structure of a tree node
    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }

    // Insert a node into the BST
    static Node insert(Node root, int value) {
        if (root == null)
            return new Node(value);

        if (value < root.data)
            root.left = insert(root.left, value);
        else if (value > root.data)
            root.right = insert(root.right, value);

        return root;
    }

    // Find the smallest node
    static Node findMin(Node root) {
        while (root.left != null)
            root = root.left;

        return root;
    }

    // Delete a node from the BST
    static Node deleteNode(Node root, int value) {
        if (root == null)
            return root;

        if (value < root.data)
            root.left = deleteNode(root.left, value);
        else if (value > root.data)
            root.right = deleteNode(root.right, value);
        else {
            if (root.left == null)
                return root.right;

            else if (root.right == null)
                return root.left;

            Node temp = findMin(root.right);
            root.data = temp.data;
            root.right = deleteNode(root.right, temp.data);
        }

        return root;
    }

    // Display tree using inorder traversal
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        Node root = null;

        // Insert elements
        root = insert(root, 50);
        root = insert(root, 30);
        root = insert(root, 70);
        root = insert(root, 20);
        root = insert(root, 40);
        root = insert(root, 60);
        root = insert(root, 80);

        System.out.print("Tree before deletion: ");
        inorder(root);

        // Delete an element
        root = deleteNode(root, 30);

        System.out.print("\nTree after deletion: ");
        inorder(root);
    }
}