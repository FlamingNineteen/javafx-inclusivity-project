import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import nodes.VolEventListItem;

/* This class allows for a place where scenes can be made. This allows for easy switching
between scenes and loosely links code. This class should only have static methods and should
never be instantiated (or inherited): therefore, it is abstract. */
public abstract class SceneManager {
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

        /* This for loop sets up the button panel to the right.
        If you want to add another button, you add a label to
        the String array. Buttons can be accessed to change
        their properties via the buttonList array. Also don't
        forget to update the size of the array to fit your
        button */
        Button[] buttonList = new Button[3];
        int c = 0;
        for (String i : new String[]{"Add", "Edit", "Remove"}) {
            buttonList[c] = new Button(i);
            buttonPanel.getChildren().add(buttonList[c]);
            c++;
        }

        buttonList[0].setOnAction(event -> {
            Stage newWindow = new Stage();
            newWindow.setTitle("Add Event");
            newWindow.setScene(getAddEventScene());
            newWindow.initModality(Modality.APPLICATION_MODAL);
            newWindow.showAndWait();
        });

        root.getChildren().addAll(events, buttonPanel);

        Scene result = new Scene(root, window_width, window_height);
        return result;
    }

    private static Scene getAddEventScene() {
        AnchorPane root = new AnchorPane();
        
        Button okButton = new Button("OK");
        Button cancelButton = new Button("Cancel");
        
        HBox buttons = new HBox();
        buttons.setSpacing(10.0);
        AnchorPane.setBottomAnchor(buttons, 10.0);
        
        buttons.getChildren().addAll(cancelButton, okButton);
        root.getChildren().add(buttons);

        Scene result = new Scene(root, 200, 200);
        return result;
    }
}
