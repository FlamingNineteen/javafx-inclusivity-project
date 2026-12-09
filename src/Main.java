import javafx.application.Application;
import javafx.stage.Stage;
import scenes.VolEventListScene;

public class Main extends Application {
    // Constants for default window properties
    private final int WINDOW_WIDTH = 640;
    private final int WINDOW_HEIGHT = 360;
    private final String WINDOW_NAME = "Volunteer Event Tracker";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        try {
            primaryStage.setTitle(WINDOW_NAME);
            primaryStage.setScene(new VolEventListScene(WINDOW_WIDTH, WINDOW_HEIGHT));
            primaryStage.show();
        }
        
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// TODO: Add tests in a new directory "test" at this project's root using JUnit testing
