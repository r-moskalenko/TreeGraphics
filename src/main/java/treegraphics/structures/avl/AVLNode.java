package treegraphics.structures.avl;

/**
 * A node of an {@link AVLTree}. A leaf has height 1.
 */
final class AVLNode {

    int key;
    int height = 1;
    AVLNode left;
    AVLNode right;

    AVLNode(int key) {
        this.key = key;
    }
}
