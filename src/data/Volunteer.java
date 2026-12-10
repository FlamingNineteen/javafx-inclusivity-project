package data;

public class Volunteer extends Person {
    /**
     * The amount of minutes that the volunteer
     * has worked at the event
     */
    private int minutes;

    /**
     * The role of the volunteer at the event.
     * Not necessary if the event does not have
     * multiple roles
     */
    private String role;

    public Volunteer(String firstName, String lastName) {
        super(firstName, lastName);
    }

    public Volunteer(String firstName, String lastName, int minutes) {
        super(firstName, lastName);
        this.minutes = minutes;
    }

    public int getMinutes() {
        return minutes;
    }

    public double getHours() {
        return ((double) minutes) / 60;
    }

    public String getRole() {
        return role;
    }

    public void setMinutes(int minutes) {
        this.minutes = (minutes < 0) ? 0 : minutes;
    }

    public void setHours(double hours) {
        this.minutes = (hours < 0) ? 0 : (int) (hours * 60);
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return super.toString() + "\nHours: " + getHours() + "\nRole: " + role;
    }
}
