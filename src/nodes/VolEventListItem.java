package nodes;

import java.time.LocalDateTime;

import data.VolEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

// TODO: Make title update when changed (use bind?)
// TODO: Make volunteer count update to reflect the actual amount of volunteers in the event
// TODO: Make date update to relfect actual date of event
// TODO: Show and update start data/time and end date/time
public class VolEventListItem extends BorderPane {
    private VolEvent volEvent;
    private Text header;
    private Text dateText;
    private Text countText;

    public VolEventListItem(String name) {
        this(new VolEvent(name));
    }

    public VolEventListItem(String name, LocalDateTime startTime, LocalDateTime endTime) {
        this(new VolEvent(name, startTime, endTime));
    }

    public VolEventListItem(VolEvent volEvent) {
        super();
        this.volEvent = volEvent;

        header = new Text(volEvent.getName());
        header.setStyle("-fx-font-size: 18px;");
        setLeft(header);

        String formattedDate= "No date";
        if (volEvent.getStartTime()!= null){
            LocalDateTime start= volEvent.getStartTime();
            formattedDate= start.getMonthValue() + "/" + start.getDayOfMonth() + "/" + start.getYear();
        }

        int volunteerCount= 0;
        if (volEvent.getVolunteers()!= null){
            volunteerCount= volEvent.getVolunteers().size();
        }

        dateText= new Text(formattedDate);
        countText= new Text(volunteerCount+ " volunteers");

        VBox rightNumbers = new VBox();
        rightNumbers.getChildren().addAll(dateText, countText);
        setRight(rightNumbers);
    }

    public VolEvent getVolEvent() {
        return volEvent;
    }

    public void setVolEvent(VolEvent volEvent) {
        this.volEvent = volEvent;
        refreshDisplay();
    }

    public void refreshDisplay(){
        if (volEvent!= null){
            header.setText(volEvent.getName());

            if (volEvent.getStartTime()!=null){
                LocalDateTime start= volEvent.getStartTime();
                dateText.setText(start.getMonthValue() + "/" + start.getDayOfMonth() + "/" + start.getYear());
            } else{
                dateText.setText("No date");
            }

            if (volEvent.getVolunteers()!= null){
                countText.setText(volEvent.getVolunteers().size() + " volunteers");
            } else{
                countText.setText("0 volunteers");
            }
        }
    }

    public void setName(String name) {
        volEvent.setName(name);
        header.setText(name);
        refreshDisplay();
    }
}
