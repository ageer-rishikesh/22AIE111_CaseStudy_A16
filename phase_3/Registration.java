// Registration.java - Manages participant registration for events
public class Registration {
    private String registrationID;
    private String participantID;
    private String eventID;
    private String status; // "CONFIRMED", "PENDING", "CANCELLED"

    public Registration(String registrationID, String participantID, String eventID) {
        this.registrationID = registrationID;
        this.participantID = participantID;
        this.eventID = eventID;
        this.status = "PENDING";
    }

    // Getters
    public String getRegistrationID() { return registrationID; }
    public String getParticipantID() { return participantID; }
    public String getEventID() { return eventID; }
    public String getStatus() { return status; }

    // Setter
    public void setStatus(String status) { this.status = status; }

    public void register(String participantID, String eventID) {
        this.participantID = participantID;
        this.eventID = eventID;
        this.status = "CONFIRMED";
        System.out.println("Registration successful!");
        System.out.println("Participant: " + participantID + " | Event: " + eventID + " | Status: " + status);
    }

    public void cancelRegistration(String registrationID) {
        if (this.registrationID.equals(registrationID)) {
            this.status = "CANCELLED";
            System.out.println("Registration " + registrationID + " has been cancelled.");
        } else {
            System.out.println("Registration ID not found.");
        }
    }

    public void getRegistrationDetails() {
        System.out.println("=== Registration Details ===");
        System.out.println("Registration ID : " + registrationID);
        System.out.println("Participant ID  : " + participantID);
        System.out.println("Event ID        : " + eventID);
        System.out.println("Status          : " + status);
    }

    @Override
    public String toString() {
        return "Registration[ID=" + registrationID + ", Status=" + status + "]";
    }
}
