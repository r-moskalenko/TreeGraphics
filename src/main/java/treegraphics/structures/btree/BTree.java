package treegraphics.structures.btree;

import java.util.ArrayList;
import java.util.List;

/**
 * A B-tree (CLRS style) with configurable minimum degree {@code t}.
 * Every node except the root holds between {@code t - 1} and {@code 2t - 1} keys.
 * Duplicate keys are allowed.
 *
 * @param <T> key type
 */
public class BTree<T extends Comparable<T>> {

    /** Minimum degree used by the no-argument constructor. */
    public static final int DEFAULT_MINIMUM_DEGREE = 3;

    private final int minimumDegree;
    private BNode<T> root = new BNode<>(true);

    public BTree() {
        this(DEFAULT_MINIMUM_DEGREE);
    }

    public BTree(int minimumDegree) {
        if (minimumDegree < 2) {
            throw new IllegalArgumentException("Minimum degree must be at least 2, was " + minimumDegree);
        }
        this.minimumDegree = minimumDegree;
    }

    public int getMinimumDegree() {
        return minimumDegree;
    }

    public boolean contains(T key) {
        return search(root, key);
    }

    public void insert(T key) {
        if (isFull(root)) {
            BNode<T> newRoot = new BNode<>(false);
            newRoot.children.add(root);
            root = newRoot;
            splitChild(newRoot, 0);
        }
        insertNonFull(root, key);
    }

    /** @return the number of levels; a tree with only an (empty or non-empty) root has height 1 */
    public int height() {
        int height = 1;
        for (BNode<T> node = root; !node.leaf; node = node.children.get(0)) {
            height++;
        }
        return height;
    }

    /** @return all keys in ascending order */
    public List<T> inOrder() {
        List<T> out = new ArrayList<>();
        inOrder(root, out);
        return out;
    }

    /** Checks the B-tree invariants (key counts, ordering, equal leaf depth). Used by tests. */
    boolean isValid() {
        return isValid(root, true, null, null) >= 0;
    }

    // ---------------------------------------------------------------- internals

    private boolean isFull(BNode<T> node) {
        return node.keyCount() == 2 * minimumDegree - 1;
    }

    private boolean search(BNode<T> node, T key) {
        int i = 0;
        while (i < node.keyCount() && key.compareTo(node.keys.get(i)) > 0) {
            i++;
        }
        if (i < node.keyCount() && key.compareTo(node.keys.get(i)) == 0) {
            return true;
        }
        return !node.leaf && search(node.children.get(i), key);
    }

    /**
     * Splits the full child {@code parent.children[i]} around its median key:
     * the median moves up into {@code parent} and the upper half becomes a new right sibling.
     */
    private void splitChild(BNode<T> parent, int i) {
        int t = minimumDegree;
        BNode<T> left = parent.children.get(i);
        BNode<T> right = new BNode<>(left.leaf);

        List<T> upperKeys = left.keys.subList(t, 2 * t - 1);
        right.keys.addAll(upperKeys);
        upperKeys.clear();

        if (!left.leaf) {
            List<BNode<T>> upperChildren = left.children.subList(t, 2 * t);
            right.children.addAll(upperChildren);
            upperChildren.clear();
        }

        T median = left.keys.remove(t - 1);
        parent.keys.add(i, median);
        parent.children.add(i + 1, right);
    }

    private void insertNonFull(BNode<T> node, T key) {
        while (true) {
            int i = node.keyCount();
            while (i > 0 && key.compareTo(node.keys.get(i - 1)) < 0) {
                i--;
            }
            if (node.leaf) {
                node.keys.add(i, key);
                return;
            }
            if (isFull(node.children.get(i))) {
                splitChild(node, i);
                if (key.compareTo(node.keys.get(i)) > 0) {
                    i++;
                }
            }
            node = node.children.get(i);
        }
    }

    private void inOrder(BNode<T> node, List<T> out) {
        for (int i = 0; i < node.keyCount(); i++) {
            if (!node.leaf) {
                inOrder(node.children.get(i), out);
            }
            out.add(node.keys.get(i));
        }
        if (!node.leaf) {
            inOrder(node.children.get(node.keyCount()), out);
        }
    }

    /** @return the depth of leaves below {@code node}, or -1 if an invariant is broken */
    private int isValid(BNode<T> node, boolean isRoot, T lower, T upper) {
        int n = node.keyCount();
        if (n > 2 * minimumDegree - 1 || (!isRoot && n < minimumDegree - 1)) {
            return -1;
        }
        for (int i = 0; i < n; i++) {
            T k = node.keys.get(i);
            if ((i > 0 && node.keys.get(i - 1).compareTo(k) > 0)
                    || (lower != null && k.compareTo(lower) < 0)
                    || (upper != null && k.compareTo(upper) > 0)) {
                return -1;
            }
        }
        if (node.leaf) {
            return node.children.isEmpty() ? 0 : -1;
        }
        if (node.children.size() != n + 1) {
            return -1;
        }
        int depth = -2;
        for (int i = 0; i <= n; i++) {
            T lo = i == 0 ? lower : node.keys.get(i - 1);
            T hi = i == n ? upper : node.keys.get(i);
            int d = isValid(node.children.get(i), false, lo, hi);
            if (d < 0 || (depth != -2 && d != depth)) {
                return -1;
            }
            depth = d;
        }
        return depth + 1;
    }
}
