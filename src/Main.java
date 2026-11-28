import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Main extends Application {
    // Constants for default window properties
    private final int WINDOW_WIDTH = 640;
    private final int WINDOW_HEIGHT = 360;
    private final String WINDOW_NAME = "Volunteer Event Tracker";

    public static BorderPane getListItem(String name) {
        BorderPane border = new BorderPane();

        Text header = new Text(name);
        header.setStyle("-fx-font-size: 18px;");
        border.setLeft(header);

        VBox rightNumbers = new VBox();
        rightNumbers.getChildren().addAll(
            new Text("08/12/2036"), // Date
            new Text("4/12") // Volunteer Count
        );
        border.setRight(rightNumbers);

        return border;
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        try {
            primaryStage.setTitle(WINDOW_NAME);

            // 
            AnchorPane root = new AnchorPane();
            
            ObservableList<BorderPane> eventList = FXCollections.<BorderPane>observableArrayList(
                getListItem("Example Event"),
                getListItem("Example Event 2"),
                getListItem("Example Event 3"),
                getListItem("Another Example Event")
            );

            // Create the ListView for the events
            ListView<BorderPane> events = new ListView<BorderPane>();
            
            // Set the Orientation of the ListView
            events.setOrientation(Orientation.VERTICAL);

            // Add the items to the ListView
            events.getItems().addAll(eventList);

            AnchorPane.setTopAnchor(events, 10.0);
            AnchorPane.setLeftAnchor(events, 10.0);
            AnchorPane.setRightAnchor(events, 85.0);
            AnchorPane.setBottomAnchor(events, 10.0);

            // TODO: Make buttons functional
            // TODO: Replace side button panel with right click menu
            VBox buttonPanel = new VBox();
            buttonPanel.setSpacing(5.0);
            AnchorPane.setTopAnchor(buttonPanel, 10.0);
            AnchorPane.setRightAnchor(buttonPanel, 10.0);

            for (String i : new String[]{"Add", "Edit", "Remove"}) {
                buttonPanel.getChildren().add(new Button(i));
            }

            root.getChildren().addAll(events, buttonPanel);
            
            // TODO: Move scene creation to another class for easier scene switching later on.
            Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
            primaryStage.setScene(scene);
            primaryStage.show();
        }
        
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
