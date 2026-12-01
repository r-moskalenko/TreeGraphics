package treegraphics.structures.bst;

/**
 * Thrown when a tree operation cannot be completed, for example when a key is not found.
 */
public final class TreeException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public TreeException(String message) {
        super(message);
    }
}
