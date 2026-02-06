package models;

public class Producer {
    private String firatName;
    private String lastName;

    public Producer(String firatName, String lastName) {
        this.firatName = firatName;
        this.lastName = lastName;
    }

    public String getFiratName() {
        return firatName;
    }

    public void setFiratName(String firatName) {
        this.firatName = firatName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "Producer{" +
                "firatName='" + firatName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}
