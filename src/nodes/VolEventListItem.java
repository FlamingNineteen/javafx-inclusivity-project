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

    public VolEventListItem(String name) {
        this(new VolEvent(name));
    }

    public VolEventListItem(String name, LocalDateTime startTime, LocalDateTime endTime) {
        this(new VolEvent(name, startTime, endTime));
    }

    public VolEventListItem(VolEvent volEvent) {
        super();
        this.volEvent = volEvent;

        Text header = new Text(volEvent.getName());
        header.setStyle("-fx-font-size: 18px;");
        setLeft(header);

        VBox rightNumbers = new VBox();
        rightNumbers.getChildren().addAll(
            new Text("08/12/2036"), // Date
            new Text("4/12") // Volunteer Count
        );
        setRight(rightNumbers);
    }

    public VolEvent getVolEvent() {
        return volEvent;
    }

    public void setVolEvent(VolEvent volEvent) {
        this.volEvent = volEvent;
    }

    public void setName(String name) {
        volEvent.setName(name);

    }
}
