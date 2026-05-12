// Attendance.java - Tracks participant attendance for events
import java.util.ArrayList;

public class Attendance {
    private String attendanceID;
    private String participantID;
    private String eventID;
    private String status; // "PRESENT", "ABSENT"

    // Static list to simulate attendance records for an event
    private static ArrayList<Attendance> attendanceRecords = new ArrayList<>();

    public Attendance(String attendanceID, String participantID, String eventID) {
        this.attendanceID = attendanceID;
        this.participantID = participantID;
        this.eventID = eventID;
        this.status = "ABSENT"; // default
    }

    // Getters
    public String getAttendanceID() { return attendanceID; }
    public String getParticipantID() { return participantID; }
    public String getEventID() { return eventID; }
    public String getStatus() { return status; }

    // Setter
    public void setStatus(String status) { this.status = status; }

    public void markAttendance(String participantID, String eventID, String status) {
        Attendance record = new Attendance(
            "ATT" + System.currentTimeMillis(), participantID, eventID
        );
        record.setStatus(status);
        attendanceRecords.add(record);
        System.out.println("Attendance marked -> Participant: " + participantID +
                           " | Event: " + eventID + " | Status: " + status);
    }

    public void viewAttendance(String eventID) {
        System.out.println("=== Attendance for Event: " + eventID + " ===");
        boolean found = false;
        for (Attendance a : attendanceRecords) {
            if (a.getEventID().equals(eventID)) {
                System.out.println("Participant: " + a.getParticipantID() + " | Status: " + a.getStatus());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No attendance records found for this event.");
        }
    }

    @Override
    public String toString() {
        return "Attendance[ID=" + attendanceID + ", Participant=" + participantID +
               ", Event=" + eventID + ", Status=" + status + "]";
    }
}
