package data;

public class Volunteer {
    private String firstName;
    private String lastName;
    private int hours;

    /**
     * The role of the volunteer at the event.
     * Not necessary if the event does not have
     * multiple roles
     */
    private String role;

    public Volunteer(String firstName, String lastName) {
        this(firstName, lastName, 0);
    }

    public Volunteer(String firstName, String lastName, int hours) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.hours = hours;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public int getHours() {
        return hours;
    }

    public String getRole() {
        return role;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
