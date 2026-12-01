package treegraphics.structures.bst;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/**
 * Iterates over the keys of a binary tree in pre-, in- or post-order.
 * The traversal is captured when the iterator is created; later changes to the tree are not seen.
 */
public final class TreeIterator implements Iterator<Integer> {

    private final Queue<TreeNode> queue = new ArrayDeque<>();

    public TreeIterator(BinaryTreeBasis tree, TraversalOrder order) {
        switch (order) {
            case PREORDER -> preorder(tree.root);
            case INORDER -> inorder(tree.root);
            case POSTORDER -> postorder(tree.root);
        }
    }

    @Override
    public boolean hasNext() {
        return !queue.isEmpty();
    }

    @Override
    public Integer next() {
        TreeNode node = queue.poll();
        if (node == null) {
            throw new NoSuchElementException();
        }
        return node.key;
    }

    private void preorder(TreeNode node) {
        if (node != null) {
            queue.add(node);
            preorder(node.left);
            preorder(node.right);
        }
    }

    private void inorder(TreeNode node) {
        if (node != null) {
            inorder(node.left);
            queue.add(node);
            inorder(node.right);
        }
    }

    private void postorder(TreeNode node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            queue.add(node);
        }
    }
}
