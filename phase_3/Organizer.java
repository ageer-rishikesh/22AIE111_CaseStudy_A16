// Organizer.java - Inherits from User; creates and manages events
import java.util.ArrayList;

public class Organizer extends User {
    private String organizerID;
    private ArrayList<String> managedEvents; // stores eventIDs

    public Organizer(String organizerID, String userID, String name, String email, String password) {
        super(userID, name, email, password);
        this.organizerID = organizerID;
        this.managedEvents = new ArrayList<>();
    }

    // Getter
    public String getOrganizerID() { return organizerID; }
    public ArrayList<String> getManagedEvents() { return managedEvents; }

    public void createEvent(String eventDetails) {
        managedEvents.add(eventDetails);
        System.out.println("Event created by " + getName() + ": " + eventDetails);
    }

    public void updateEvent(String eventID, String details) {
        System.out.println("Event " + eventID + " updated with details: " + details);
    }

    public void deleteEvent(String eventID) {
        if (managedEvents.remove(eventID)) {
            System.out.println("Event " + eventID + " deleted by " + getName());
        } else {
            System.out.println("Event " + eventID + " not found in managed events.");
        }
    }

    public void viewRegistrations(String eventID) {
        System.out.println("Viewing registrations for event: " + eventID);
        // In a full system, this would query the Registration store
    }

    @Override
    public String toString() {
        return "Organizer[ID=" + organizerID + ", Name=" + getName() + "]";
    }
}
