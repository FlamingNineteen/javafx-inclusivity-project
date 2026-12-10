package nodes;

import java.time.LocalDateTime;

import data.VolEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

// TODO: Fix a bug where time shows as 0:0
public class VolEventListItem extends BorderPane {
    private VolEvent volEvent;
    private Text header;
    private Text startDateText;
    private Text endDateText;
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

        String formattedStartDate= "No start date";
        if (volEvent.getStartTime()!= null){
            LocalDateTime start= volEvent.getStartTime();
            formattedStartDate= "Starts at " + dateTimeToString(start);
        }

        String formattedEndDate= "No end date";
        if (volEvent.getEndTime()!= null){
            LocalDateTime end= volEvent.getEndTime();
            formattedEndDate= "Ends at " + dateTimeToString(end);
        }

        int volunteerCount= 0;
        if (volEvent.getVolunteers()!= null){
            volunteerCount= volEvent.getVolunteers().size();
        }

        startDateText= new Text(formattedStartDate);
        endDateText = new Text(formattedEndDate);
        countText= new Text(volunteerCount+ " volunteers");

        VBox rightNumbers = new VBox();
        rightNumbers.getChildren().addAll(startDateText, endDateText, countText);
        setRight(rightNumbers);
    }

    public VolEvent getVolEvent() {
        return volEvent;
    }

    public void setVolEvent(VolEvent volEvent) {
        this.volEvent = volEvent;
        refreshDisplay();
    }
    private String formatDateTime(LocalDateTime dt){
        String min= String.valueOf(dt.getMinute());
        if (dt.getMinute()< 10){
            min= "0"+ min;
        }
        return dt.getMonthValue()+ "/" +dt.getDayOfMonth() + "/" +dt.getYear()+ " " + dt.getHour() + ":" + min;
    }

    public void refreshDisplay(){
        if (volEvent!= null){
            header.setText(volEvent.getName());

            if (volEvent.getStartTime()!=null){
                LocalDateTime start= volEvent.getStartTime();
                startDateText.setText("Starts at " + dateTimeToString(start));
            } else{
                startDateText.setText("No date");
            }

            if (volEvent.getEndTime()!=null){
                LocalDateTime end= volEvent.getEndTime();
                endDateText.setText("Ends at " + dateTimeToString(end));
            } else{
                endDateText.setText("No date");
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

    private String dateTimeToString(LocalDateTime d) {
        return d.getMonthValue() + "/" + d.getDayOfMonth() + "/" + d.getYear() + ", " + d.getHour() + ":" + d.getMinute();
    }
}
