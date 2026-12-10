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
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import nodes.VolEventListItem;

public final class VolCompareScene extends Scene{
    public VolCompareScene(ListView<VolEventListItem> events){
        this(events, 420, 340);
    }

    public VolCompareScene(ListView<VolEventListItem> events, int width, int height) {
        AnchorPane root= new AnchorPane();

        ComboBox<String> modeBox= new ComboBox<String>();
        modeBox.getItems().addAll("Hours", "Events");
        modeBox.setValue("Hours");
        AnchorPane.setTopAnchor(modeBox, 10.0);
        AnchorPane.setLeftAnchor(modeBox, 10.0);

        Button compareButton= new Button("Compare");
        AnchorPane.setTopAnchor(compareButton, 10.0);
        AnchorPane.setLeftAnchor(compareButton, 130.0);

        ObservableList<String> resultList= FXCollections.<String>observableArrayList();
        ListView<String> resultView= new ListView<String>(resultList);
        AnchorPane.setTopAnchor(resultView, 45.0);
        AnchorPane.setLeftAnchor(resultView, 10.0);
        AnchorPane.setRightAnchor(resultView, 10.0);
        AnchorPane.setBottomAnchor(resultView, 50.0);

        Label statusLabel= new Label("");
        AnchorPane.setLeftAnchor(statusLabel, 10.0);
        AnchorPane.setBottomAnchor(statusLabel, 15.0);

        Button closeButton= new Button("Close");
        closeButton.setOnAction(e ->{
            Stage window= (Stage) closeButton.getScene().getWindow();
            window.close();
        });

        HBox bottomRow= new HBox();
        bottomRow.setSpacing(8.0);
        bottomRow.getChildren().addAll(closeButton);
        AnchorPane.setRightAnchor(bottomRow, 10.0);
        AnchorPane.setBottomAnchor(bottomRow, 10.0);

        compareButton.setOnAction(e ->{
            resultList.clear();

            ArrayList<String> names= new ArrayList<String>();
            ArrayList<Double> totalHours= new ArrayList<Double>();
            ArrayList<Integer> eventCounts= new ArrayList<Integer>();

            for (int i= 0; i<events.getItems().size(); i++){
                VolEvent volEvent= events.getItems().get(i).getVolEvent();
                if (volEvent!= null){
                    ArrayList<Volunteer> volList=volEvent.getVolunteers(); //check rq
                    for (int j= 0; j<volList.size(); j++){
                        Volunteer v= volList.get(j);
                        String fullName= v.getName();

                        int foundIndex= -1;
                        for (int k= 0; k< names.size(); k++) {
                            if (names.get(k).equals(fullName)) {
                                foundIndex= k;
                            }
                        }

                        if (foundIndex>= 0) {
                            totalHours.set(foundIndex, totalHours.get(foundIndex)+ v.getHours());
                            eventCounts.set(foundIndex, eventCounts.get(foundIndex)+ 1);
                        } else {
                            names.add(fullName);
                            totalHours.add(v.getHours());
                            eventCounts.add(1);
                        }
                    }
                }
            }

            for (int i= 0; i< names.size(); i++){
                for (int j= i+1; j<names.size(); j++){
                    boolean shouldSwap= false;
                    if ("Hours".equals(modeBox.getValue())){
                        if (totalHours.get(j)> totalHours.get(i)){
                            shouldSwap= true;
                        }
                    } else{
                        if (eventCounts.get(j)>eventCounts.get(i)){
                            shouldSwap= true;
                        }
                    }

                    if (shouldSwap){
                        String tempName= names.get(i);
                        names.set(i, names.get(j));
                        names.set(j, tempName);

                        double tempHours= totalHours.get(i);
                        totalHours.set(i, totalHours.get(j));
                        totalHours.set(j, tempHours);

                        int tempCount= eventCounts.get(i);
                        eventCounts.set(i, eventCounts.get(j));
                        eventCounts.set(j, tempCount);
                    }
                }
            }

            for (int i= 0; i< names.size(); i++){
                resultList.add(
                    (i + 1) + ". " + names.get(i) + " - " + totalHours.get(i) + " hrs (" + eventCounts.get(i) + " events)" //check syntax
                );
            }

            if (names.isEmpty()){
                statusLabel.setText("No volunteers found across events.");
            } else{
                statusLabel.setText("Top: " + names.get(0));
            }
        });

        root.getChildren().addAll(modeBox, compareButton, resultView, statusLabel, bottomRow);
        super(root, width, height);
    }
}
