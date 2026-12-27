import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class HelloWorld extends Application{

    @Override
    public void start(Stage stage) throws Exception{

        stage.setTitle("First JavaFX Application");
        // stage.setWidth(400);
        // stage.setHeight(250);

        Button button = new Button("Click Me");

        button.setOnAction(new EventHandler<ActionEvent>() {
            
            @Override
            public void handle(ActionEvent event) {
                System.out.println("Button clicked Nigga!");
            }

        });

        StackPane stackPane = new StackPane();
        stackPane.getChildren().add(button);

        Scene scene = new Scene(stackPane, 400, 250);
        
        stage.setScene(scene);
        stage.show();

    }
    public static void main(String[] args) {
        Application.launch(HelloWorld.class, args);
    }
    
}
