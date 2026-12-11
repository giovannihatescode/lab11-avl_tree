public class AVLTreeDriver {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        // Insert values to test rotations
        int[] keys = {10, 20, 30, 5, 4, 8, 25};

        for (int key : keys) {
            System.out.println("Inserting: " + key);
            tree.insert(key);
        }

        // Print all three traversals
        System.out.println("\nFinal Tree Traversals:");

        System.out.print("Inorder: ");
        tree.inorder();

        System.out.print("Preorder: ");
        tree.preorder();

        System.out.print("Postorder: ");
        tree.postorder();

        // Expected Inorder: 4 5 8 10 20 25 30
        // Expected Preorder: 10 5 4 8 25 20 30
        // Expected Postorder: 4 8 5 20 30 25 10
    }
}