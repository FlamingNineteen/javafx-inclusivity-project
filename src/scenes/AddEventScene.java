package scenes;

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
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public final class AddEventScene extends Scene {
    public AddEventScene(ListView<VolEventListItem> events) {
        this(events, 280, 260);
    }

    public AddEventScene(ListView<VolEventListItem> events, int width, int height){
        AnchorPane root= new AnchorPane();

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
        startTimeField.setPromptText("Start time (e.g. 6:00)");
        AnchorPane.setTopAnchor(startTimeField, 85.0);
        AnchorPane.setLeftAnchor(startTimeField, 15.0);
        AnchorPane.setRightAnchor(startTimeField, 15.0);

        DatePicker endDatePicker= new DatePicker();
        AnchorPane.setTopAnchor(endDatePicker, 120.0);
        AnchorPane.setLeftAnchor(endDatePicker, 15.0);
        AnchorPane.setRightAnchor(endDatePicker, 15.0);

        TextField endTimeField=new TextField();
        endTimeField.setPromptText("End time (e.g. 7:00)");
        AnchorPane.setTopAnchor(endTimeField, 155.0);
        AnchorPane.setLeftAnchor(endTimeField, 15.0);
        AnchorPane.setRightAnchor(endTimeField, 15.0);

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
                
                // Make sure hour field is correct
                LocalTime startHour = LocalTime.NOON;
                LocalTime endHour = LocalTime.NOON;

                String stf = startTimeField.getText();
                String etf = endTimeField.getText();

                // Make it so it can format
                if (stf.charAt(1) == ':') {
                    stf = "0" + stf;
                }

                if (etf.charAt(1) == ':') {
                    etf = "0" + stf;
                }

                try {
                    startHour = LocalTime.parse(stf);
                } catch (DateTimeParseException e) {
                    e.printStackTrace();
                    // We just pass midnight if the times are incorrectly formatted.
                }

                try {
                    endHour = LocalTime.parse(etf);
                } catch (DateTimeParseException e) {
                    e.printStackTrace();
                    // We just pass midnight if the times are incorrectly formatted.
                }

                if (startD != null && endD != null && endD.isBefore(startD)) {
                    errorLabel.setText("Pick a proper date");
                } else {
                    VolEvent newEvent = new VolEvent(newName);
                    if (startD != null) {
                        newEvent.setStartTime(startD.atTime(startHour));
                    }
                    if (endD != null) {
                        newEvent.setEndTime(endD.atTime(endHour));
                    }
                    events.getItems().add(new VolEventListItem(newEvent));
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

        root.getChildren().addAll(nameField, startDatePicker, startTimeField, endDatePicker, endTimeField, errorLabel, buttons);
        //return new Scene(root, 240, 140);
        super(root, width, height);
    }
}
