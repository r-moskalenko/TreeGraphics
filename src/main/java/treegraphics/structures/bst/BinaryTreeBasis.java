package treegraphics.structures.bst;

/**
 * Common state and operations shared by binary trees: the root and emptiness checks.
 */
public abstract class BinaryTreeBasis {

    protected TreeNode root;

    protected BinaryTreeBasis() {
        root = null;
    }

    protected BinaryTreeBasis(int rootKey) {
        root = new TreeNode(rootKey);
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void makeEmpty() {
        root = null;
    }

    /**
     * @return the root node, or {@code null} when the tree is empty
     */
    public TreeNode getRoot() {
        return root;
    }
}
