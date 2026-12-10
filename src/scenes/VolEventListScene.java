package scenes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import nodes.VolEventListItem;

/* This class allows for a place where scenes can be made. This allows for easy switching
between scenes and loosely links code. This class should only have static methods and should
never be instantiated (or inherited): therefore, it is abstract. */
public final class VolEventListScene extends Scene {
    public VolEventListScene(final int window_width, final int window_height) {
        AnchorPane root = new AnchorPane();
        
        ObservableList<VolEventListItem> eventList = FXCollections.<VolEventListItem>observableArrayList(
            // TEMP: Remove this later on (maybe implement saving but it's not needed by the rubric)
            new VolEventListItem("Example Event 1")
            
        );

        // Create the ListView for the events
        ListView<VolEventListItem> events = new ListView<VolEventListItem>();
        
        // Set the Orientation of the ListView
        events.setOrientation(Orientation.VERTICAL);

        // Add the items to the ListView
        events.getItems().addAll(eventList);

        AnchorPane.setTopAnchor(events, 10.0);
        AnchorPane.setLeftAnchor(events, 10.0);
        AnchorPane.setRightAnchor(events, 85.0);
        AnchorPane.setBottomAnchor(events, 10.0);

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
        Button[] buttonList = new Button[5];
        int c = 0;
        for (String i : new String[]{"Add", "Edit", "View", "Remove", "Compare"}) {
            buttonList[c] = new Button(i);
            buttonPanel.getChildren().add(buttonList[c]);
            c++;
        }

        buttonList[0].setOnAction(event -> {
            Stage newWindow = new Stage();
            newWindow.setTitle("Add Event");
            newWindow.setScene(new AddEventScene(events));
            newWindow.initModality(Modality.APPLICATION_MODAL);
            newWindow.showAndWait();
        });

        buttonList[1].setOnAction(event->{
            int selectedIndex= events.getSelectionModel().getSelectedIndex();
            if (selectedIndex>= 0){
                VolEventListItem selectedItem = (VolEventListItem) events.getItems().get(selectedIndex);
                Stage editWindow= new Stage();
                editWindow.setTitle("Edit Event");
                editWindow.setScene(new EditEventScene(selectedItem, events));
                editWindow.initModality(Modality.APPLICATION_MODAL);
                editWindow.showAndWait();
            }
        });
        
        buttonList[2].setOnAction(event->{
            int selectedIndex= events.getSelectionModel().getSelectedIndex();
            if (selectedIndex>= 0){
                VolEventListItem selectedItem = (VolEventListItem) events.getItems().get(selectedIndex);
                Stage editWindow= new Stage();
                editWindow.setTitle("Event Settings");
                editWindow.setScene(new ViewEventScene(selectedItem));
                editWindow.initModality(Modality.APPLICATION_MODAL);
                editWindow.showAndWait();
                selectedItem.refreshDisplay();
                events.refresh();
            }
        });

        buttonList[3].setOnAction(event->{
            int selectedIndex= events.getSelectionModel().getSelectedIndex();
            if (selectedIndex>= 0){
                events.getItems().remove(selectedIndex);
            }
        });

        buttonList[4].setOnAction(event ->{
            Stage compareWindow= new Stage();
            compareWindow.setTitle("Compare Volunteers");
            compareWindow.setScene(new VolCompareScene(events));
            compareWindow.initModality(Modality.APPLICATION_MODAL);
            compareWindow.showAndWait();
        });
        
        root.getChildren().addAll(events, buttonPanel);

        super(root, window_width, window_height);
    }
}
