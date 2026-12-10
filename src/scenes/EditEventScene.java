package scenes;

import java.time.LocalDate;

import data.VolEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import nodes.VolEventListItem;

public final class EditEventScene extends Scene {
    public EditEventScene(VolEventListItem selectedItem, ListView<VolEventListItem> events) {
        this(selectedItem, events, 280, 260);
    }

    public EditEventScene(VolEventListItem selectedItem, ListView<VolEventListItem> events, int width, int height) {
        AnchorPane root= new AnchorPane();
        VolEvent targetEvent = selectedItem.getVolEvent();

        TextField nameField= new TextField();
        nameField.setPromptText("Event name");
        AnchorPane.setTopAnchor(nameField, 15.0);
        AnchorPane.setLeftAnchor(nameField, 15.0);
        AnchorPane.setRightAnchor(nameField, 15.0);

        DatePicker startDatePicker= new DatePicker();
        AnchorPane.setTopAnchor(startDatePicker, 50.0);
        AnchorPane.setLeftAnchor(startDatePicker, 15.0);
        AnchorPane.setRightAnchor(startDatePicker, 15.0);

        TextField startTimeField= new TextField();
        startTimeField.setPromptText("Start time");
        AnchorPane.setTopAnchor(startTimeField, 85.0);
        AnchorPane.setLeftAnchor(startTimeField, 15.0);
        AnchorPane.setRightAnchor(startTimeField, 15.0);

        DatePicker endDatePicker= new DatePicker();
        AnchorPane.setTopAnchor(endDatePicker, 120.0);
        AnchorPane.setLeftAnchor(endDatePicker, 15.0);
        AnchorPane.setRightAnchor(endDatePicker, 15.0);

        TextField endTimeField= new TextField();
        endTimeField.setPromptText("End time");
        AnchorPane.setTopAnchor(endTimeField, 155.0);
        AnchorPane.setLeftAnchor(endTimeField, 15.0);
        AnchorPane.setRightAnchor(endTimeField, 15.0);

        if (targetEvent!= null) {
            nameField.setText(targetEvent.getName());
        }

        Label errorLabel= new Label("");
        AnchorPane.setTopAnchor(errorLabel, 190.0);
        AnchorPane.setLeftAnchor(errorLabel, 15.0);

        Button okButton= new Button("OK");
        Button cancelButton = new Button("Cancel");

        okButton.setOnAction(event ->{
            String newName= nameField.getText().trim();
            if (newName.isEmpty()){
                errorLabel.setText("Name cannot be empty");
            } else {
                LocalDate startD = startDatePicker.getValue();
                LocalDate endD = endDatePicker.getValue();

                if (startD != null && endD != null && endD.isBefore(startD)) {
                    errorLabel.setText("Pick a proper date");
                } else {
                    if (targetEvent != null) {
                        targetEvent.setName(newName);
                        if (startD != null) {
                            targetEvent.setStartTime(startD.atStartOfDay());
                        }
                        if (endD != null) {
                            targetEvent.setEndTime(endD.atStartOfDay());
                        }
                    }
                    if (selectedItem != null) {
                        selectedItem.refreshDisplay();
                    }
                    events.refresh();
                    Stage window = (Stage) okButton.getScene().getWindow();
                    window.close();
                }
            }
        });

        cancelButton.setOnAction(event ->{
            Stage window= (Stage) cancelButton.getScene().getWindow();
            window.close();
        });

        HBox buttons= new HBox();
        buttons.setSpacing(10.0);
        AnchorPane.setBottomAnchor(buttons, 10.0);
        AnchorPane.setRightAnchor(buttons, 10.0);
        buttons.getChildren().addAll(cancelButton, okButton);

        root.getChildren().addAll(nameField, startDatePicker,startTimeField, endDatePicker,  endTimeField, errorLabel, buttons);
        super(root, 280, 260);
    }
}
