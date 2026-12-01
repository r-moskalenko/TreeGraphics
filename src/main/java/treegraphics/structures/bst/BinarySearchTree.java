package treegraphics.structures.bst;

import java.util.ArrayList;
import java.util.List;

/**
 * An unbalanced binary search tree of unique integer keys.
 * Inserting a key that is already present leaves the tree unchanged.
 */
public class BinarySearchTree extends BinaryTreeBasis {

    public BinarySearchTree() {
        super();
    }

    public BinarySearchTree(int rootKey) {
        super(rootKey);
    }

    /**
     * Inserts a key.
     *
     * @return the node holding the key: the new node, or the existing one if the key was already present
     */
    public TreeNode insert(int key) {
        if (root == null) {
            root = new TreeNode(key);
            return root;
        }
        TreeNode node = root;
        while (true) {
            if (key == node.key) {
                return node;
            }
            if (key < node.key) {
                if (node.left == null) {
                    node.left = new TreeNode(key);
                    return node.left;
                }
                node = node.left;
            } else {
                if (node.right == null) {
                    node.right = new TreeNode(key);
                    return node.right;
                }
                node = node.right;
            }
        }
    }

    /**
     * @return the node holding the key, or {@code null} if it is not in the tree
     */
    public TreeNode find(int key) {
        TreeNode node = root;
        while (node != null && node.key != key) {
            node = key < node.key ? node.left : node.right;
        }
        return node;
    }

    public boolean contains(int key) {
        return find(key) != null;
    }

    /**
     * Removes a key. A node with two children is replaced by its in-order successor.
     *
     * @throws TreeException if the key is not in the tree
     */
    public void delete(int key) {
        root = delete(root, key);
    }

    private TreeNode delete(TreeNode node, int key) {
        if (node == null) {
            throw new TreeException("Item not found: " + key);
        }
        if (key < node.key) {
            node.left = delete(node.left, key);
        } else if (key > node.key) {
            node.right = delete(node.right, key);
        } else {
            return removeNode(node);
        }
        return node;
    }

    /** Unlinks {@code node} and returns the subtree that takes its place. */
    private TreeNode removeNode(TreeNode node) {
        if (node.left == null) {
            return node.right;
        }
        if (node.right == null) {
            return node.left;
        }
        node.key = leftmost(node.right).key;
        node.right = deleteLeftmost(node.right);
        return node;
    }

    private static TreeNode leftmost(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    private static TreeNode deleteLeftmost(TreeNode node) {
        if (node.left == null) {
            return node.right;
        }
        node.left = deleteLeftmost(node.left);
        return node;
    }

    /**
     * Returns the keys visited on the way from the root to {@code key}, both ends included.
     *
     * @throws TreeException if the key is not in the tree
     */
    public List<Integer> pathTo(int key) {
        List<Integer> path = new ArrayList<>();
        TreeNode node = root;
        while (node != null) {
            path.add(node.key);
            if (key == node.key) {
                return path;
            }
            node = key < node.key ? node.left : node.right;
        }
        throw new TreeException("Item not found: " + key);
    }

    /** @return the number of levels in the tree; 0 when empty */
    public int height() {
        return height(root);
    }

    /** @return the number of keys in the tree */
    public int size() {
        return size(root);
    }

    private static int height(TreeNode node) {
        return node == null ? 0 : Math.max(height(node.left), height(node.right)) + 1;
    }

    private static int size(TreeNode node) {
        return node == null ? 0 : size(node.left) + size(node.right) + 1;
    }
}
