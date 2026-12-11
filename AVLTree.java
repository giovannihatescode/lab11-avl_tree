class AVLNode {
    int key, height;
    AVLNode left, right;

    AVLNode(int key) {
        this.key = key;
        height = 1;
        left = null;
        right = null;
    }
}

public class AVLTree {

    AVLNode root;

    // Return the height of a node
    int height(AVLNode N) {
        return N == null ? 0 : N.height;
    }

    int max(int a, int b) {
        return Math.max(a, b);
    }

    // Calculate the balance factor
    int getBalance(AVLNode N) {
        if (N == null) {
            return 0;
        }

        return height(N.left) - height(N.right);
    }

    // Right rotation
    AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode temp = x.right;

        x.right = y;
        y.left = temp;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // Left rotation
    AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode temp = y.left;

        y.left = x;
        x.right = temp;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Left-right double rotation
    AVLNode leftRightRotate(AVLNode z) {
        z.left = leftRotate(z.left);
        return rightRotate(z);
    }

    // Right-left double rotation
    AVLNode rightLeftRotate(AVLNode y) {
        y.right = rightRotate(y.right);
        return leftRotate(y);
    }

    public void insert(int key) {
        root = insert(root, key);
    }

    private AVLNode insert(AVLNode node, int key) {

        // Insert a new node
        if (node == null) {
            return new AVLNode(key);
        }

        if (key < node.key) {
            node.left = insert(node.left, key);
        } else if (key > node.key) {
            node.right = insert(node.right, key);
        } else {
            return node;
        }

        // Update the node height
        node.height = 1 + max(
            height(node.left), height(node.right)
        );

        int balance = getBalance(node);

        // Left-left case
        if (balance > 1 && key < node.left.key) {
            System.out.println("Right rotation");
            return rightRotate(node);
        }

        // Right-right case
        if (balance < -1 && key > node.right.key) {
            System.out.println("Left rotation");
            return leftRotate(node);
        }

        // Left-right case
        if (balance > 1 && key > node.left.key) {
            System.out.println("Left-right rotation");
            return leftRightRotate(node);
        }

        // Right-left case
        if (balance < -1 && key < node.right.key) {
            System.out.println("Right-left rotation");
            return rightLeftRotate(node);
        }

        return node;
    }

    // Inorder traversal
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(AVLNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }

    // Preorder traversal
    public void preorder() {
        preorder(root);
        System.out.println();
    }

    private void preorder(AVLNode node) {
        if (node != null) {
            System.out.print(node.key + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    // Postorder traversal
    public void postorder() {
        postorder(root);
        System.out.println();
    }

    private void postorder(AVLNode node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.key + " ");
        }
    }
}