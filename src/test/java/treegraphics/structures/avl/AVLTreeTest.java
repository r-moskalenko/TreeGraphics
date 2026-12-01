package treegraphics.structures.avl;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Random;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

class AVLTreeTest {

    @Test
    void classicInsertExampleIsBalanced() {
        AVLTree tree = new AVLTree();
        for (int key : new int[] {10, 20, 30, 40, 50, 25}) {
            tree.insert(key);
        }
        assertEquals(List.of(30, 20, 10, 25, 40, 50), tree.preOrder());
        assertEquals(3, tree.height());
    }

    @Test
    void classicDeleteExampleRebalances() {
        AVLTree tree = new AVLTree();
        for (int key : new int[] {9, 5, 10, 0, 6, 11, -1, 1, 2}) {
            tree.insert(key);
        }
        assertEquals(List.of(9, 1, 0, -1, 5, 2, 6, 10, 11), tree.preOrder());
        tree.delete(10);
        assertEquals(List.of(1, 0, -1, 9, 5, 2, 6, 11), tree.preOrder());
    }

    @Test
    void randomOperationsMatchTreeSetAndStayBalanced() {
        Random random = new Random(42);
        AVLTree tree = new AVLTree();
        TreeSet<Integer> expected = new TreeSet<>();
        for (int i = 0; i < 5000; i++) {
            int key = random.nextInt(500);
            if (random.nextBoolean()) {
                tree.insert(key);
                expected.add(key);
            } else {
                tree.delete(key);
                expected.remove(key);
            }
        }
        assertEquals(List.copyOf(expected), tree.inOrder());
        int n = expected.size();
        double maxAvlHeight = 1.45 * (Math.log(n + 2) / Math.log(2));
        assertTrue(tree.height() <= maxAvlHeight, "height " + tree.height() + " for " + n + " keys");
    }
}
