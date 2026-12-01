package treegraphics;

import java.util.Objects;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Entry point: opens a window with an interactive binary search tree.
 */
public class App extends Application {

    private static final String MAIN_VIEW = "/treegraphics/ui/tree-view.fxml";

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull(App.class.getResource(MAIN_VIEW),
                "Missing resource " + MAIN_VIEW));
        stage.setTitle("TreeGraphics: Binary Search Tree");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
