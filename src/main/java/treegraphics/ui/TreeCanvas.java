package treegraphics.ui;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import treegraphics.structures.bst.BinarySearchTree;
import treegraphics.structures.bst.TreeNode;
import treegraphics.ui.shapes.EdgeLine;
import treegraphics.ui.shapes.NodeCircle;

/**
 * A canvas that draws a {@link BinarySearchTree}, optionally highlighting a root-to-node path.
 *
 * <p>Layout: each level gets an equal horizontal band of height {@code canvasHeight / treeHeight};
 * each node is centered in the horizontal slice it was given, and its two children split that slice in half.
 * The canvas redraws itself whenever it is resized.
 */
public final class TreeCanvas extends Canvas {

    private final BinarySearchTree tree;

    /** Keys on the currently highlighted path; empty when nothing is highlighted. */
    private Set<Integer> highlighted = Set.of();

    public TreeCanvas(BinarySearchTree tree) {
        this.tree = tree;
        widthProperty().addListener(evt -> redraw());
        heightProperty().addListener(evt -> redraw());
    }

    /** Draws the tree with no highlighting. */
    public void drawTree() {
        highlighted = Set.of();
        redraw();
    }

    /** Draws the tree and highlights the nodes and edges along {@code pathKeys}. */
    public void drawPath(Collection<Integer> pathKeys) {
        highlighted = new HashSet<>(pathKeys);
        redraw();
    }

    private void redraw() {
        GraphicsContext gc = getGraphicsContext2D();
        gc.clearRect(0, 0, getWidth(), getHeight());

        TreeNode root = tree.getRoot();
        if (root == null) {
            return;
        }
        double levelHeight = getHeight() / tree.height();
        // Edges first so that the circles are painted on top of them.
        drawEdges(gc, root, 0, getWidth(), 0, levelHeight);
        drawNodes(gc, root, 0, getWidth(), 0, levelHeight);
    }

    private static Point2D center(double xMin, double xMax, double y, double levelHeight) {
        return new Point2D((xMin + xMax) / 2, y + levelHeight / 2);
    }

    private void drawEdges(GraphicsContext gc, TreeNode node,
                           double xMin, double xMax, double y, double levelHeight) {
        Point2D from = center(xMin, xMax, y, levelHeight);
        double xMid = (xMin + xMax) / 2;
        double childY = y + levelHeight;

        if (node.hasLeft()) {
            Point2D to = center(xMin, xMid, childY, levelHeight);
            new EdgeLine(from, to, isOnPath(node) && isOnPath(node.getLeft())).draw(gc);
            drawEdges(gc, node.getLeft(), xMin, xMid, childY, levelHeight);
        }
        if (node.hasRight()) {
            Point2D to = center(xMid, xMax, childY, levelHeight);
            new EdgeLine(from, to, isOnPath(node) && isOnPath(node.getRight())).draw(gc);
            drawEdges(gc, node.getRight(), xMid, xMax, childY, levelHeight);
        }
    }

    private void drawNodes(GraphicsContext gc, TreeNode node,
                           double xMin, double xMax, double y, double levelHeight) {
        new NodeCircle(node.getKey(), center(xMin, xMax, y, levelHeight), isOnPath(node)).draw(gc);

        double xMid = (xMin + xMax) / 2;
        double childY = y + levelHeight;
        if (node.hasLeft()) {
            drawNodes(gc, node.getLeft(), xMin, xMid, childY, levelHeight);
        }
        if (node.hasRight()) {
            drawNodes(gc, node.getRight(), xMid, xMax, childY, levelHeight);
        }
    }

    private boolean isOnPath(TreeNode node) {
        return highlighted.contains(node.getKey());
    }
}
