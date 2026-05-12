// Participant.java - Inherits from User; can register for events
import java.util.ArrayList;

public class Participant extends User {
    private String participantID;
    private ArrayList<String> registeredEvents; // stores eventIDs

    public Participant(String participantID, String userID, String name, String email, String password) {
        super(userID, name, email, password);
        this.participantID = participantID;
        this.registeredEvents = new ArrayList<>();
    }

    // Getter
    public String getParticipantID() { return participantID; }
    public ArrayList<String> getRegisteredEvents() { return registeredEvents; }

    public void registerForEvent(String eventID) {
        if (!registeredEvents.contains(eventID)) {
            registeredEvents.add(eventID);
            System.out.println(getName() + " registered for event: " + eventID);
        } else {
            System.out.println("Already registered for event: " + eventID);
        }
    }

    public void viewEvents() {
        if (registeredEvents.isEmpty()) {
            System.out.println("No events registered yet.");
        } else {
            System.out.println("Events registered by " + getName() + ":");
            for (String eventID : registeredEvents) {
                System.out.println("  - " + eventID);
            }
        }
    }

    public void viewRegistrationStatus(String eventID) {
        if (registeredEvents.contains(eventID)) {
            System.out.println("Status for event " + eventID + ": Registered");
        } else {
            System.out.println("Status for event " + eventID + ": Not Registered");
        }
    }

    @Override
    public String toString() {
        return "Participant[ID=" + participantID + ", Name=" + getName() + "]";
    }
}
