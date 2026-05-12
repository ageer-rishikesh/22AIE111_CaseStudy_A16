// Main.java - Driver class to demonstrate the Smart Event Management Platform
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Initialize sample data
        Admin admin = new Admin("ADM001", "U001", "Alice Admin", "alice@admin.com", "admin123");
        Organizer organizer = new Organizer("ORG001", "U002", "Bob Organizer", "bob@org.com", "org123");
        Participant p1 = new Participant("PAR001", "U003", "Charlie", "charlie@mail.com", "pass123");
        Event event1 = new Event("EVT001", "Tech Summit 2025", new Date(), "10:00 AM", "Main Auditorium", "ORG001");
        Attendance attendance = new Attendance("ATT000", "", "");

        boolean exit = false;

        while (!exit) {
            System.out.println("\n========================================");
            System.out.println("  Smart Event Management Platform");
            System.out.println("========================================");
            System.out.println("1. Admin Operations");
            System.out.println("2. Organizer Operations");
            System.out.println("3. Participant Operations");
            System.out.println("4. Attendance Operations");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = 0;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } else {
                scanner.nextLine(); // consume invalid input
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1: // Admin Operations
                    handleAdminMenu(scanner, admin, p1);
                    break;
                case 2: // Organizer Operations
                    handleOrganizerMenu(scanner, organizer, event1);
                    break;
                case 3: // Participant Operations
                    handleParticipantMenu(scanner, p1);
                    break;
                case 4: // Attendance Operations
                    handleAttendanceMenu(scanner, attendance);
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void handleAdminMenu(Scanner scanner, Admin admin, Participant p1) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Login");
            System.out.println("2. Monitor System");
            System.out.println("3. Manage Users");
            System.out.println("4. Logout");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = 0;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Password: ");
                    String pass = scanner.nextLine();
                    admin.login(email, pass);
                    break;
                case 2:
                    admin.monitorSystem();
                    break;
                case 3:
                    admin.manageUsers(p1.toString());
                    break;
                case 4:
                    admin.logout();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void handleOrganizerMenu(Scanner scanner, Organizer organizer, Event event1) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Organizer Menu ---");
            System.out.println("1. Login");
            System.out.println("2. Create Event (Demo)");
            System.out.println("3. Update Event");
            System.out.println("4. View Registrations");
            System.out.println("5. Logout");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = 0;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Password: ");
                    String pass = scanner.nextLine();
                    organizer.login(email, pass);
                    break;
                case 2:
                    System.out.print("Enter Event Name: ");
                    String name = scanner.nextLine();
                    Event newEvent = new Event("EVT" + (int)(Math.random()*1000), name, new Date(), "10:00 AM", "TBD", organizer.getOrganizerID());
                    organizer.createEvent(newEvent.toString());
                    break;
                case 3:
                    System.out.print("Event ID: ");
                    String eid = scanner.nextLine();
                    System.out.print("New Details: ");
                    String details = scanner.nextLine();
                    organizer.updateEvent(eid, details);
                    break;
                case 4:
                    System.out.print("Event ID: ");
                    String vid = scanner.nextLine();
                    organizer.viewRegistrations(vid);
                    break;
                case 5:
                    organizer.logout();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void handleParticipantMenu(Scanner scanner, Participant p1) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Participant Menu ---");
            System.out.println("1. Login");
            System.out.println("2. Register for Event");
            System.out.println("3. View Events");
            System.out.println("4. View Registration Status");
            System.out.println("5. Logout");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = 0;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Password: ");
                    String pass = scanner.nextLine();
                    p1.login(email, pass);
                    break;
                case 2:
                    System.out.print("Event ID: ");
                    String eid = scanner.nextLine();
                    p1.registerForEvent(eid);
                    break;
                case 3:
                    p1.viewEvents();
                    break;
                case 4:
                    System.out.print("Event ID: ");
                    String sid = scanner.nextLine();
                    p1.viewRegistrationStatus(sid);
                    break;
                case 5:
                    p1.logout();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void handleAttendanceMenu(Scanner scanner, Attendance attendance) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Attendance Menu ---");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choice: ");
            
            int choice = 0;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Participant ID: ");
                    String pid = scanner.nextLine();
                    System.out.print("Event ID: ");
                    String eid = scanner.nextLine();
                    System.out.print("Status (PRESENT/ABSENT): ");
                    String status = scanner.nextLine();
                    attendance.markAttendance(pid, eid, status);
                    break;
                case 2:
                    System.out.print("Event ID: ");
                    String veid = scanner.nextLine();
                    attendance.viewAttendance(veid);
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


}
