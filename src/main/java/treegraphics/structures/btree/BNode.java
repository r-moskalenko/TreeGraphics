package treegraphics.structures.btree;

import java.util.ArrayList;
import java.util.List;

/**
 * A node of a {@link BTree}: sorted keys and, for internal nodes, {@code keys.size() + 1} children.
 */
final class BNode<T extends Comparable<T>> {

    final List<T> keys = new ArrayList<>();
    final List<BNode<T>> children = new ArrayList<>();
    boolean leaf;

    BNode(boolean leaf) {
        this.leaf = leaf;
    }

    int keyCount() {
        return keys.size();
    }
}
