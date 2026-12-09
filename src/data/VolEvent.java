package data;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * A volunteer event
 */
public class VolEvent {
    /**
     * Name of the event
     */
    private String name;

    /**
     * The time and date the event starts.
     * Can be null
     */
    private LocalDateTime startTime;

    /**
     * The time and date the event ends.
     * Can be null
     */
    private LocalDateTime endTime;

    /**
     * List of volunteers
     */
    private ArrayList<Volunteer> volunteers;

    public VolEvent() {
        this("", null, null);
    }

    public VolEvent(String name) {
        this(name, null, null);
    }

    public VolEvent(String name, LocalDateTime startTime, LocalDateTime endTime) {
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.volunteers = new ArrayList<Volunteer>();
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public ArrayList<Volunteer> getVolunteers() {
        return volunteers;
    }

    public Volunteer getVolunteer(int index) {
        return volunteers.get(index);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public void addVolunteers(Volunteer volunteers) {
        this.volunteers.add(volunteers);
    }

    public void setVolunteer(int index, Volunteer volunteer) {
        this.volunteers.set(index, volunteer);
    }
}
