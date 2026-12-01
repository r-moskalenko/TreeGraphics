package treegraphics.ui.shapes;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * An edge between a parent and a child node. Highlighted edges (on a search path) are blue.
 */
public final class EdgeLine {

    private static final double WIDTH = 4;

    private final Point2D start;
    private final Point2D end;
    private final boolean highlighted;

    public EdgeLine(Point2D start, Point2D end, boolean highlighted) {
        this.start = start;
        this.end = end;
        this.highlighted = highlighted;
    }

    public void draw(GraphicsContext gc) {
        gc.setLineWidth(WIDTH);
        gc.setStroke(highlighted ? Palette.BLUE : Palette.GREY);
        gc.strokeLine(start.getX(), start.getY(), end.getX(), end.getY());
    }

    @Override
    public String toString() {
        return "EdgeLine[(" + start.getX() + ", " + start.getY() + ") -> (" + end.getX() + ", " + end.getY() + ")]";
    }
}
