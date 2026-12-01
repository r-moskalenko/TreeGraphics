package treegraphics.ui.shapes;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

/**
 * A tree node drawn as a filled circle with its key centered inside.
 * Highlighted circles (nodes on a search path) use inverted colors.
 */
public final class NodeCircle {

    public static final int RADIUS = 26;
    private static final double BORDER_WIDTH = 3;
    private static final Font FONT = Font.font("Cooper Black", FontWeight.BOLD, 16);

    private final int key;
    private final Point2D center;
    private final boolean highlighted;

    public NodeCircle(int key, Point2D center, boolean highlighted) {
        this.key = key;
        this.center = center;
        this.highlighted = highlighted;
    }

    public void draw(GraphicsContext gc) {
        Color fill = highlighted ? Palette.MINT : Palette.BLUE;
        Color border = highlighted ? Palette.BLUE : Palette.GREY;
        Color textColor = highlighted ? Palette.BLUE : Palette.WHITE;

        double left = center.getX() - RADIUS;
        double top = center.getY() - RADIUS;

        gc.setLineWidth(BORDER_WIDTH);
        gc.setFill(fill);
        gc.fillOval(left, top, 2 * RADIUS, 2 * RADIUS);
        gc.setStroke(border);
        gc.strokeOval(left, top, 2 * RADIUS, 2 * RADIUS);

        String label = Integer.toString(key);
        Text measure = new Text(label);
        measure.setFont(FONT);
        double textWidth = measure.getLayoutBounds().getWidth();
        double ascent = measure.getBaselineOffset();

        gc.setFont(FONT);
        gc.setFill(textColor);
        gc.fillText(label, center.getX() - textWidth / 2, center.getY() + ascent / 4);
    }

    @Override
    public String toString() {
        return "NodeCircle[key=" + key + ", center=(" + center.getX() + ", " + center.getY() + ")]";
    }
}
