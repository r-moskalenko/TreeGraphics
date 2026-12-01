package treegraphics.ui;

import java.util.StringJoiner;
import java.util.function.IntConsumer;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import treegraphics.structures.bst.BinarySearchTree;
import treegraphics.structures.bst.TraversalOrder;
import treegraphics.structures.bst.TreeException;
import treegraphics.structures.bst.TreeIterator;

/**
 * Controller for {@code tree-view.fxml}: wires the buttons to the tree and the canvas.
 */
public final class TreeViewController {

    /** Keys inserted when the window opens. */
    private static final int[] INITIAL_KEYS = {50, 25, 30, 12, 10, 75, 70, 80, 110};

    /** Vertical space left below the canvas for the button bar. */
    private static final double BUTTON_BAR_HEIGHT = 50;

    @FXML private BorderPane rootContainer;
    @FXML private TextArea traversalOutput;
    @FXML private TextField keyInput;

    private final BinarySearchTree tree = new BinarySearchTree();
    private TreeCanvas canvas;

    @FXML
    private void initialize() {
        for (int key : INITIAL_KEYS) {
            tree.insert(key);
        }
        canvas = new TreeCanvas(tree);
        rootContainer.setCenter(canvas);
        canvas.widthProperty().bind(rootContainer.widthProperty());
        canvas.heightProperty().bind(rootContainer.heightProperty().subtract(BUTTON_BAR_HEIGHT));
        canvas.drawTree();
    }

    // ---------------------------------------------------------------- button handlers

    @FXML
    private void onInsert() {
        withKey("inserting", key -> {
            tree.insert(key);
            canvas.drawTree();
        });
    }

    @FXML
    private void onSearch() {
        withKey("searching for", key -> canvas.drawPath(tree.pathTo(key)));
    }

    @FXML
    private void onDelete() {
        withKey("deleting", key -> {
            tree.delete(key);
            canvas.drawTree();
        });
    }

    @FXML
    private void onClear() {
        new Alert(Alert.AlertType.CONFIRMATION, "Do you want to empty the tree?", ButtonType.OK)
                .showAndWait()
                .filter(response -> response == ButtonType.OK)
                .ifPresent(response -> {
                    tree.makeEmpty();
                    canvas.drawTree();
                    traversalOutput.clear();
                });
    }

    @FXML
    private void onInorder() {
        showTraversal(TraversalOrder.INORDER);
    }

    @FXML
    private void onPreorder() {
        showTraversal(TraversalOrder.PREORDER);
    }

    @FXML
    private void onPostorder() {
        showTraversal(TraversalOrder.POSTORDER);
    }

    // ---------------------------------------------------------------- helpers

    /**
     * Parses the key in the input field and passes it to {@code action}.
     * Shows an error dialog if the input is not a number or the key is not in the tree.
     */
    private void withKey(String verb, IntConsumer action) {
        int key;
        try {
            key = Integer.parseInt(keyInput.getText().trim());
        } catch (NumberFormatException e) {
            showError("Error " + verb + " value. The input field can only accept numbers.");
            return;
        }
        try {
            action.accept(key);
        } catch (TreeException e) {
            canvas.drawTree();
            showError("Value " + key + " is not in the tree.");
        }
    }

    private void showTraversal(TraversalOrder order) {
        StringJoiner keys = new StringJoiner(" ");
        new TreeIterator(tree, order).forEachRemaining(key -> keys.add(key.toString()));
        traversalOutput.setText(keys.toString());
    }

    private static void showError(String message) {
        new Alert(Alert.AlertType.ERROR, message, ButtonType.OK).showAndWait();
    }
}
