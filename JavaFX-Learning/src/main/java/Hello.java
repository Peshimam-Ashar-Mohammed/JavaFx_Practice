import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/** Select Run Java on this class in VS Code. */
public final class Hello {
    private Hello() {
    }

    public static void main(String[] args) {
        Application.launch(HelloWindow.class, args);
    }

    /** Public and static so JavaFX can construct it when the launcher starts. */
    public static class HelloWindow extends Application {
        @Override
        public void start(Stage stage) {
            stage.setTitle("Hello");
            stage.setScene(new Scene(new StackPane(new Label("Hello")), 400, 250));
            stage.show();
        }
    }
}
