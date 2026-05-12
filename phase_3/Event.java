// Event.java - Represents an event in the system
import java.util.Date;

public class Event {
    private String eventID;
    private String title;
    private Date date;
    private String time;
    private String location;
    private String organizerID;
    private boolean isPublished;

    public Event(String eventID, String title, Date date, String time, String location, String organizerID) {
        this.eventID = eventID;
        this.title = title;
        this.date = date;
        this.time = time;
        this.location = location;
        this.organizerID = organizerID;
        this.isPublished = false;
    }

    // Getters
    public String getEventID() { return eventID; }
    public String getTitle() { return title; }
    public Date getDate() { return date; }
    public String getTime() { return time; }
    public String getLocation() { return location; }
    public String getOrganizerID() { return organizerID; }
    public boolean isPublished() { return isPublished; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setDate(Date date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setLocation(String location) { this.location = location; }

    public void createEvent(String details) {
        System.out.println("Event created: " + details);
    }

    public void updateEvent(String details) {
        System.out.println("Event " + eventID + " updated: " + details);
    }

    public void publishEvent() {
        this.isPublished = true;
        System.out.println("Event '" + title + "' has been published successfully.");
    }

    public void getEventDetails() {
        System.out.println("=== Event Details ===");
        System.out.println("ID       : " + eventID);
        System.out.println("Title    : " + title);
        System.out.println("Date     : " + date);
        System.out.println("Time     : " + time);
        System.out.println("Location : " + location);
        System.out.println("Organizer: " + organizerID);
        System.out.println("Published: " + isPublished);
    }

    @Override
    public String toString() {
        return "Event[ID=" + eventID + ", Title=" + title + ", Location=" + location + "]";
    }
}
