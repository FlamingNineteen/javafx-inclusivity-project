package scenes;

import java.util.ArrayList;

import data.VolEvent;
import data.Volunteer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import nodes.VolEventListItem;

public final class ViewEventScene extends Scene {
    public ViewEventScene(VolEventListItem eventLi) {
        this(eventLi.getVolEvent(), eventLi, 400, 320);
    }

    public ViewEventScene(VolEvent event, VolEventListItem eventLi, int width, int height) {
        AnchorPane root = new AnchorPane();

        ObservableList<String> volunteerDisplayList = FXCollections.<String>observableArrayList();
        ListView<String> volunteerListView = new ListView<String>(volunteerDisplayList);
        AnchorPane.setTopAnchor(volunteerListView, 10.0);
        AnchorPane.setLeftAnchor(volunteerListView, 10.0);
        AnchorPane.setRightAnchor(volunteerListView, 10.0);
        AnchorPane.setBottomAnchor(volunteerListView, 150.0);

        ArrayList<Volunteer> eventVolunteers = event.getVolunteers();
        for (int i = 0; i < eventVolunteers.size(); i++) {
            Volunteer v = eventVolunteers.get(i);
            volunteerDisplayList.add(v.getName() + " - " + v.getRole() + " (" + v.getHours() + " hrs)");
        }

        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First name");
        AnchorPane.setLeftAnchor(firstNameField, 10.0);
        AnchorPane.setBottomAnchor(firstNameField, 115.0);

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last name");
        AnchorPane.setLeftAnchor(lastNameField, 180.0);
        AnchorPane.setBottomAnchor(lastNameField, 115.0);

        TextField hoursField = new TextField();
        hoursField.setPromptText("Hours");
        hoursField.setPrefWidth(70.0);
        AnchorPane.setLeftAnchor(hoursField, 10.0);
        AnchorPane.setBottomAnchor(hoursField, 80.0);

        ComboBox<String> roleBox = new ComboBox<String>();
        roleBox.getItems().addAll("Setup", "Check-In", "Distribution", "Cleanup");
        roleBox.setPromptText("Role");
        AnchorPane.setLeftAnchor(roleBox, 90.0);
        AnchorPane.setBottomAnchor(roleBox, 80.0);

        TextField newRoleField= new TextField();
        newRoleField.setPromptText("New role");
        newRoleField.setPrefWidth(120.0);
        AnchorPane.setLeftAnchor(newRoleField, 10.0);
        AnchorPane.setBottomAnchor(newRoleField, 45.0);

        Button addRoleButton=new Button("Add Role");
        AnchorPane.setLeftAnchor(addRoleButton, 138.0);
        AnchorPane.setBottomAnchor(addRoleButton, 45.0);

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
        Button updateButton = new Button("Update");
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
                double hours = Double.parseDouble(hoursText);
                Volunteer newVol = new Volunteer(first, last, (int) (hours * 60));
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

            eventLi.refreshDisplay();
        });

        updateButton.setOnAction(e -> {
            int selectedIndex = volunteerListView.getSelectionModel().getSelectedIndex();

            String first = firstNameField.getText().trim();
            String last = lastNameField.getText().trim();
            String role = roleBox.getValue();

            try {
                double hours = Double.parseDouble(hoursField.getText());
                if (hours > 0) {
                    event.getVolunteer(selectedIndex).setHours(hours);
                }
            }
            catch (Exception err) {
                errorLabel.setText("Hours needs to be a number");
            }

            if (!first.isEmpty()) {
                event.getVolunteer(selectedIndex).setFirstName(first);
            }
            if (!last.isEmpty()) {
                event.getVolunteer(selectedIndex).setLastName(last);
            }
            if (role != null) {
                event.getVolunteer(selectedIndex).setRole(role);
            }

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
        });

        removeButton.setOnAction(e -> {
            int selectedIndex = volunteerListView.getSelectionModel().getSelectedIndex();
            if (selectedIndex >= 0) {
                event.getVolunteers().remove(selectedIndex);
                volunteerDisplayList.remove(selectedIndex);
            }

            eventLi.refreshDisplay();
        });

        closeButton.setOnAction(e -> {
            Stage window = (Stage) closeButton.getScene().getWindow();
            window.close();
        });

        HBox buttonRow = new HBox();
        buttonRow.setSpacing(8.0);
        buttonRow.getChildren().addAll(addButton, updateButton, removeButton, closeButton);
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

        super(root, 400, 320);
    }
}
