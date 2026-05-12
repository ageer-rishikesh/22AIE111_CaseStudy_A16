# Smart Event Management Platform

## Project Title
**Smart Event Management Platform**

## Team Members
| Name | Role |
| :--- | :--- |
| Ageer rishikesh|
| Veeresh Boya |
| Manith Rao |
| Sai Rithvin |
## Problem Description
Organizing large-scale events involves managing multiple stakeholders, including administrators, organizers, and participants. Tracking registrations, updating event details in real-time, and monitoring attendance can be complex and error-prone when done manually. 

The **Smart Event Management Platform** solves this by providing a centralized, role-based system:
- **Admins**: Monitor system health and manage user accounts.
- **Organizers**: Create, publish, and update events, and view registration lists.
- **Participants**: Browse events, register for sessions, and track their registration status.
- **Attendance Management**: A streamlined way to mark and track participant attendance for specific events.

## How to Run the Code
Ensure you have the Java Development Kit (JDK) installed on your system.

1. **Navigate to the project root directory:**
   ```bash
   cd c:/Users/BALAJI/Downloads/A16
   ```

2. **Compile the Java files:**
   ```bash
   javac phase_3/*.java
   ```

3. **Run the application:**
   ```bash
   java phase_3.Main
   ```

## Sample Input/Output
### Main Menu
```text
========================================
  Smart Event Management Platform
========================================
1. Admin Operations
2. Organizer Operations
3. Participant Operations
4. Attendance Operations
5. Exit
Choose an option: 3
```

### Participant Menu
```text
--- Participant Menu ---
1. Login
2. Register for Event
3. View Events
4. View Registration Status
5. Logout
6. Back to Main Menu
Choice: 2
Event ID: EVT001
[Output] Successfully registered for Tech Summit 2025 (EVT001)
```

### Attendance Tracking
```text
--- Attendance Menu ---
1. Mark Attendance
2. View Attendance
3. Back to Main Menu
Choice: 1
Participant ID: PAR001
Event ID: EVT001
Status (PRESENT/ABSENT): PRESENT
[Output] Attendance marked: PAR001 is PRESENT for EVT001
```

## Tools/Technologies Used
- **Language**: Java (JDK 8+)
- **Concepts**: Object-Oriented Programming (Inheritance, Polymorphism, Encapsulation), Collections Framework (ArrayList), Date/Time API.
- **Input Handling**: Java Scanner API for menu-driven interaction.
- **Development Environment**: VS Code / Command Line.
