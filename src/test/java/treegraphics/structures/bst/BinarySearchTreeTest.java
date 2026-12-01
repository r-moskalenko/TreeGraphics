package treegraphics.structures.bst;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class BinarySearchTreeTest {

    private static final int[] KEYS = {50, 25, 30, 12, 10, 75, 70, 80, 110};

    private static BinarySearchTree sampleTree() {
        BinarySearchTree tree = new BinarySearchTree();
        for (int key : KEYS) {
            tree.insert(key);
        }
        return tree;
    }

    private static List<Integer> traverse(BinarySearchTree tree, TraversalOrder order) {
        List<Integer> keys = new ArrayList<>();
        new TreeIterator(tree, order).forEachRemaining(keys::add);
        return keys;
    }

    @Test
    void traversalsMatchTheSampleTree() {
        BinarySearchTree tree = sampleTree();
        assertEquals(List.of(10, 12, 25, 30, 50, 70, 75, 80, 110), traverse(tree, TraversalOrder.INORDER));
        assertEquals(List.of(50, 25, 12, 10, 30, 75, 70, 80, 110), traverse(tree, TraversalOrder.PREORDER));
        assertEquals(List.of(10, 12, 30, 25, 70, 110, 80, 75, 50), traverse(tree, TraversalOrder.POSTORDER));
        assertEquals(4, tree.height());
        assertEquals(9, tree.size());
    }

    @Test
    void duplicateInsertReturnsExistingNode() {
        BinarySearchTree tree = sampleTree();
        TreeNode existing = tree.find(30);
        assertSame(existing, tree.insert(30));
        assertEquals(9, tree.size());
    }

    @Test
    void pathToFollowsSearchPath() {
        BinarySearchTree tree = sampleTree();
        assertEquals(List.of(50, 25, 30), tree.pathTo(30));
        assertEquals(List.of(50), tree.pathTo(50));
        assertEquals(List.of(50, 75, 80, 110), tree.pathTo(110));
        assertThrows(TreeException.class, () -> tree.pathTo(999));
    }

    @Test
    void deleteHandlesLeafOneChildAndTwoChildren() {
        BinarySearchTree tree = sampleTree();
        tree.delete(10);   // leaf
        tree.delete(80);   // one child
        tree.delete(50);   // two children: replaced by successor 70
        assertEquals(70, tree.getRoot().getKey());
        assertEquals(List.of(12, 25, 30, 70, 75, 110), traverse(tree, TraversalOrder.INORDER));
        assertThrows(TreeException.class, () -> tree.delete(999));
    }

    @Test
    void makeEmptyClearsTree() {
        BinarySearchTree tree = sampleTree();
        tree.makeEmpty();
        assertTrue(tree.isEmpty());
        assertEquals(0, tree.height());
        assertFalse(new TreeIterator(tree, TraversalOrder.INORDER).hasNext());
    }
}
