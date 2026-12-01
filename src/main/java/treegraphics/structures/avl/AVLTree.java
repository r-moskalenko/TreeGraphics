package treegraphics.structures.avl;

import java.util.ArrayList;
import java.util.List;

/**
 * A self-balancing (AVL) binary search tree of unique integer keys.
 * After every insert or delete, the heights of any node's two subtrees differ by at most one.
 */
public class AVLTree {

    private AVLNode root;

    /** Inserts a key; inserting a key that is already present does nothing. */
    public void insert(int key) {
        root = insert(root, key);
    }

    /** Removes a key; removing a key that is not present does nothing. */
    public void delete(int key) {
        root = delete(root, key);
    }

    public boolean contains(int key) {
        AVLNode node = root;
        while (node != null && node.key != key) {
            node = key < node.key ? node.left : node.right;
        }
        return node != null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    /** @return the number of levels in the tree; 0 when empty */
    public int height() {
        return height(root);
    }

    /** @return the key at the root, or {@code null} when the tree is empty */
    public Integer rootKey() {
        return root == null ? null : root.key;
    }

    /** @return the keys in pre-order (root, left subtree, right subtree) */
    public List<Integer> preOrder() {
        List<Integer> keys = new ArrayList<>();
        preOrder(root, keys);
        return keys;
    }

    /** @return the keys in ascending order */
    public List<Integer> inOrder() {
        List<Integer> keys = new ArrayList<>();
        inOrder(root, keys);
        return keys;
    }

    // ---------------------------------------------------------------- insert / delete

    private AVLNode insert(AVLNode node, int key) {
        if (node == null) {
            return new AVLNode(key);
        }
        if (key < node.key) {
            node.left = insert(node.left, key);
        } else if (key > node.key) {
            node.right = insert(node.right, key);
        } else {
            return node; // duplicates are ignored
        }
        return rebalance(node);
    }

    private AVLNode delete(AVLNode node, int key) {
        if (node == null) {
            return null;
        }
        if (key < node.key) {
            node.left = delete(node.left, key);
        } else if (key > node.key) {
            node.right = delete(node.right, key);
        } else if (node.left == null || node.right == null) {
            // zero or one child: replace the node with that child (or nothing)
            node = (node.left != null) ? node.left : node.right;
        } else {
            // two children: copy the in-order successor's key here, then delete the successor
            AVLNode successor = minValueNode(node.right);
            node.key = successor.key;
            node.right = delete(node.right, successor.key);
        }
        return node == null ? null : rebalance(node);
    }

    // ---------------------------------------------------------------- balancing

    /**
     * Updates the node's height and applies the rotation for whichever of the four
     * imbalance cases (left-left, left-right, right-right, right-left) applies.
     */
    private AVLNode rebalance(AVLNode node) {
        updateHeight(node);
        int balance = balanceFactor(node);

        if (balance > 1) {
            if (balanceFactor(node.left) < 0) {
                node.left = rotateLeft(node.left);  // left-right case
            }
            return rotateRight(node);               // left-left case
        }
        if (balance < -1) {
            if (balanceFactor(node.right) > 0) {
                node.right = rotateRight(node.right); // right-left case
            }
            return rotateLeft(node);                  // right-right case
        }
        return node;
    }

    private static AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        y.left = x.right;
        x.right = y;
        updateHeight(y);
        updateHeight(x);
        return x;
    }

    private static AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        x.right = y.left;
        y.left = x;
        updateHeight(x);
        updateHeight(y);
        return y;
    }

    private static int height(AVLNode node) {
        return node == null ? 0 : node.height;
    }

    private static void updateHeight(AVLNode node) {
        node.height = Math.max(height(node.left), height(node.right)) + 1;
    }

    private static int balanceFactor(AVLNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    private static AVLNode minValueNode(AVLNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // ---------------------------------------------------------------- traversal

    private static void preOrder(AVLNode node, List<Integer> out) {
        if (node != null) {
            out.add(node.key);
            preOrder(node.left, out);
            preOrder(node.right, out);
        }
    }

    private static void inOrder(AVLNode node, List<Integer> out) {
        if (node != null) {
            inOrder(node.left, out);
            out.add(node.key);
            inOrder(node.right, out);
        }
    }
}
