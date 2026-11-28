import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import nodes.VolEventListItem;

public class SceneManager {
    public static Scene getEventListScene(final int window_width, final int window_height) {
        AnchorPane root = new AnchorPane();
        
        ObservableList<BorderPane> eventList = FXCollections.<BorderPane>observableArrayList(
            new VolEventListItem(),
            new VolEventListItem(),
            new VolEventListItem(),
            new VolEventListItem()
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

        Scene result = new Scene(root, window_width, window_height);
        return result;
    }
}
