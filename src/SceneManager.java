import java.util.ArrayList;

import data.VolEvent;
import data.Volunteer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import nodes.VolEventListItem;
import javafx.scene.control.TextField;
import javafx.scene.control.DatePicker;

/* This class allows for a place where scenes can be made. This allows for easy switching
between scenes and loosely links code. This class should only have static methods and should
never be instantiated (or inherited): therefore, it is abstract. */
public abstract class SceneManager {
    public static Scene getEventListScene(final int window_width, final int window_height) {
        AnchorPane root = new AnchorPane();
        
        ObservableList<VolEventListItem> eventList = FXCollections.<VolEventListItem>observableArrayList(
            // TODO: Don't hardcode this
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
        Button[] buttonList = new Button[4];
        int c = 0;
        for (String i : new String[]{"Add", "Edit", "View", "Remove"}) {
            buttonList[c] = new Button(i);
            buttonPanel.getChildren().add(buttonList[c]);
            c++;
        }

        buttonList[0].setOnAction(event -> {
            Stage newWindow = new Stage();
            newWindow.setTitle("Add Event");
            newWindow.setScene(getAddEventScene(events));
            newWindow.initModality(Modality.APPLICATION_MODAL);
            newWindow.showAndWait();
        });

        buttonList[1].setOnAction(event->{
            int selectedIndex= events.getSelectionModel().getSelectedIndex();
            if (selectedIndex>= 0){
                VolEventListItem selectedItem = (VolEventListItem) events.getItems().get(selectedIndex);
                Stage editWindow= new Stage();
                editWindow.setTitle("Edit Event");
                editWindow.setScene(getEditEventScene(selectedItem, events));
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
                editWindow.setScene(getEditVolunteersScene(selectedItem.getVolEvent()));
                editWindow.initModality(Modality.APPLICATION_MODAL);
                editWindow.showAndWait();
            }
        });

        buttonList[3].setOnAction(event->{
            int selectedIndex= events.getSelectionModel().getSelectedIndex();
            if (selectedIndex>= 0){
                events.getItems().remove(selectedIndex);
            }
        });
        
        root.getChildren().addAll(events, buttonPanel);

        Scene result= new Scene(root, window_width, window_height);
        return result;
    }

    // TODO: Make it so you can set the start and end date and time of an event when adding it
    private static Scene getAddEventScene(ListView<VolEventListItem> events){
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
                VolEvent newEvent=new VolEvent(newName);
                if (startDatePicker.getValue()!= null){
                    newEvent.setStartTime(startDatePicker.getValue().atStartOfDay());
                }
                if (endDatePicker.getValue()!= null){
                    newEvent.setEndTime(endDatePicker.getValue().atStartOfDay());
                }
                events.getItems().add(new VolEventListItem(newEvent));
                Stage window= (Stage) okButton.getScene().getWindow();
                window.close(); 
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
        return new Scene(root, 280, 260);
    }

    // TODO: Make it so you can change the start and end date and time of an event when adding it
    private static Scene getEditEventScene(VolEventListItem selectedItem, ListView<VolEventListItem> events){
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
                if (targetEvent!= null){
                    targetEvent.setName(newName);
                    if (startDatePicker.getValue()!= null){
                        targetEvent.setStartTime(startDatePicker.getValue().atStartOfDay()); //learned this from google
                    }
                    if (endDatePicker.getValue()!= null){
                        targetEvent.setEndTime(endDatePicker.getValue().atStartOfDay());
                    }
                }
                events.refresh();
                Stage window= (Stage) okButton.getScene().getWindow();
                window.close(); 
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
        return new Scene(root, 280, 260);
    }

    private static Scene getEditVolunteersScene(VolEvent event) {
        AnchorPane root = new AnchorPane();

        ObservableList<String> volunteerDisplayList = FXCollections.<String>observableArrayList();
        ListView<String> volunteerListView = new ListView<String>(volunteerDisplayList);
        AnchorPane.setTopAnchor(volunteerListView, 10.0);
        AnchorPane.setLeftAnchor(volunteerListView, 10.0);
        AnchorPane.setRightAnchor(volunteerListView, 10.0);
        AnchorPane.setBottomAnchor(volunteerListView, 120.0);

        ArrayList<Volunteer> eventVolunteers = event.getVolunteers();
        for (int i = 0; i < eventVolunteers.size(); i++) {
            Volunteer v = eventVolunteers.get(i);
            volunteerDisplayList.add(v.getName() + " - " + v.getRole() + " (" + v.getHours() + " hrs)");
        }

        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First name");
        AnchorPane.setLeftAnchor(firstNameField, 10.0);
        AnchorPane.setBottomAnchor(firstNameField, 80.0);

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last name");
        AnchorPane.setLeftAnchor(lastNameField, 140.0);
        AnchorPane.setBottomAnchor(lastNameField, 80.0);

        TextField hoursField = new TextField();
        hoursField.setPromptText("Hours");
        hoursField.setPrefWidth(70.0);
        AnchorPane.setLeftAnchor(hoursField, 10.0);
        AnchorPane.setBottomAnchor(hoursField, 45.0);

        // TODO: Add an option in the dropdown to add more roles
        ComboBox<String> roleBox = new ComboBox<String>();
        roleBox.getItems().addAll("Setup", "Check-In", "Distribution", "Cleanup");
        roleBox.setPromptText("Role");
        AnchorPane.setLeftAnchor(roleBox, 90.0);
        AnchorPane.setBottomAnchor(roleBox, 45.0);

        TextField newRoleField= new TextField();
        newRoleField.setPromptText("New role");
        newRoleField.setPrefWidth(120.0);
        AnchorPane.setLeftAnchor(newRoleField, 10.0);
        AnchorPane.setBottomAnchor(newRoleField, 40.0);

        Button addRoleButton=new Button("Add Role");
        AnchorPane.setLeftAnchor(addRoleButton, 138.0);
        AnchorPane.setBottomAnchor(addRoleButton, 40.0);

        Label errorLabel = new Label("");
        AnchorPane.setLeftAnchor(errorLabel, 10.0);
        AnchorPane.setBottomAnchor(errorLabel, 12.0);

        addRoleButton.setOnAction(e ->{
            String customRole= newRoleField.getText().trim();
            if (customRole.isEmpty()){
                errorLabel.setText("Type a role name first");
            } else{
                roleBox.getItems().add(customRole);
                roleBox.setValue(customRole);
                newRoleField.clear();
                errorLabel.setText("");
            }
        });

        Button addButton = new Button("Add");
        Button removeButton = new Button("Remove");
        Button closeButton = new Button("Close");

        addButton.setOnAction(e -> {
            String first = firstNameField.getText().trim();
            String last = lastNameField.getText().trim();
            String role = roleBox.getValue();
            String hoursText = hoursField.getText().trim();

            if (first.isEmpty() || last.isEmpty()) {
                errorLabel.setText("Enter first and last name");
            } else if (role == null) {
                errorLabel.setText("Choose a role");
            } else if (hoursText.isEmpty()) {
                errorLabel.setText("Enter hours");
            } else {
                int hours = Integer.parseInt(hoursText);
                Volunteer newVol = new Volunteer(first, last, hours);
                newVol.setRole(role);
                event.addVolunteers(newVol);

                volunteerDisplayList.clear();
                ArrayList<Volunteer> updated = event.getVolunteers();
                for (int i = 0; i < updated.size(); i++) {
                    Volunteer v = updated.get(i);
                    volunteerDisplayList.add(v.getName() + " - " + v.getRole() + " (" + v.getHours() + " hrs)");
                }

                firstNameField.clear();
                lastNameField.clear();
                hoursField.clear();
                roleBox.setValue(null);
                errorLabel.setText("");
            }
        });

        removeButton.setOnAction(e -> {
            int selectedIndex = volunteerListView.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0) {
                event.getVolunteers().remove(selectedIndex);
                volunteerDisplayList.remove(selectedIndex);
            }
        });

        closeButton.setOnAction(e -> {
            Stage window = (Stage) closeButton.getScene().getWindow();
            window.close();
        });

        HBox buttonRow = new HBox();
        buttonRow.setSpacing(8.0);
        buttonRow.getChildren().addAll(addButton, removeButton, closeButton);
        AnchorPane.setRightAnchor(buttonRow, 10.0);
        AnchorPane.setBottomAnchor(buttonRow, 10.0);

        root.getChildren().addAll(
            volunteerListView,
            firstNameField,
            lastNameField,
            hoursField,
            roleBox,
            newRoleField,
            addRoleButton,
            errorLabel,
            buttonRow
        );

        return new Scene(root, 400, 320);
    }
}
