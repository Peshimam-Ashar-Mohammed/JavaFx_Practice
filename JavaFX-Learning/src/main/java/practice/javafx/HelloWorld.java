package practice.javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HelloWorld extends Application {
    @Override
    public void start(Stage stage) {
        Label greeting = new Label("Hello World!");
        greeting.setStyle("-fx-font-size: 28px;");

        Scene scene = new Scene(new StackPane(greeting), 400, 250);

        stage.setTitle("JavaFX Practice");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
