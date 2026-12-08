package data;

public abstract class Person{
    private String firstName;
    private String lastName;

    public Person(String firstName, String lastName) {
        if (firstName== null || firstName.trim().isEmpty()){
            throw new IllegalArgumentException("First name cannot be empty.");
        } else{
            this.firstName= firstName.trim();
        }

        if (lastName== null || lastName.trim().isEmpty()){
            throw new IllegalArgumentException("Last name cannot be empty.");
        } else{
            this.lastName= lastName.trim();
        }
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getName(){
        return firstName+ " "+lastName;
    }

    public void setFirstName(String firstName) {
        if (firstName != null && !firstName.trim().isEmpty()){
            this.firstName= firstName.trim();
        }
    }

    public void setLastName(String lastName) {
        if (lastName!= null && !lastName.trim().isEmpty()) {
            this.lastName= lastName.trim();
        }
    }

    public abstract String getSummary();

    @Override
    public String toString(){
        return getName();
    }
}