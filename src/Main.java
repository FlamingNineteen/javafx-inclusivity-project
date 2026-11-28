import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Main extends Application {
    // Constants for default window size
    private final int WINDOW_WIDTH = 640;
    private final int WINDOW_HEIGHT = 480;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Title");

        /* TODO: Probably better to switch to a list instead of a VBox for volunteer events menu.
        Certain JavaFX list elements add checkboxes and button items that we can
        use for creating, sorting, editing or deleting events */ 
        VBox root = new VBox();
        root.setPadding(new Insets(8.0));
        root.setSpacing(8);

        BorderPane border = new BorderPane();

        Text header = new Text("Example Event");
        header.setStyle("-fx-font-size: 18px;");
        border.setLeft(header);

        VBox rightNumbers = new VBox();
        rightNumbers.getChildren().addAll(
            new Text("08/12/2036"), // Date
            new Text("4/12") // Volunteer Count
        );
        border.setRight(rightNumbers);

        Line line = new Line(0, 0, 0, 0);
        line.endXProperty().bind(border.widthProperty());

        root.getChildren().addAll(border, line);
        
        // TODO: Move scene creation to another class for easier scene switching later on.
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
