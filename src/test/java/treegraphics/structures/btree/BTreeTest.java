package treegraphics.structures.btree;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;

class BTreeTest {

    @Test
    void emptyTreeContainsNothing() {
        BTree<Integer> tree = new BTree<>();
        assertFalse(tree.contains(1));
        assertEquals(1, tree.height());
        assertTrue(tree.inOrder().isEmpty());
    }

    @Test
    void randomInsertsKeepInvariantsForSeveralDegrees() {
        for (int degree = 2; degree <= 5; degree++) {
            Random random = new Random(degree);
            BTree<Integer> tree = new BTree<>(degree);
            List<Integer> inserted = new ArrayList<>();
            for (int i = 0; i < 2000; i++) {
                int key = random.nextInt(1000);
                tree.insert(key);
                inserted.add(key);
            }
            Collections.sort(inserted);
            assertTrue(tree.isValid(), "invariants broken for t=" + degree);
            assertEquals(inserted, tree.inOrder());
            for (int key : inserted) {
                assertTrue(tree.contains(key));
            }
            assertFalse(tree.contains(-1));
        }
    }

    @Test
    void rejectsDegreeBelowTwo() {
        assertThrows(IllegalArgumentException.class, () -> new BTree<Integer>(1));
    }
}
