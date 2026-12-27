import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/** Select Run Java on this class in VS Code. */
public final class World {
    private World() {
    }

    public static void main(String[] args) {
        Application.launch(WorldWindow.class, args);
    }

    /** Public and static so JavaFX can construct it when the launcher starts. */
    public static class WorldWindow extends Application {
        @Override
        public void start(Stage stage) {
            stage.setTitle("World");
            stage.setScene(new Scene(new StackPane(new Label("World")), 400, 250));
            stage.show();
        }
    }
}
