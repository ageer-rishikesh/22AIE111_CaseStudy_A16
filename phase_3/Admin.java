// Admin.java - Inherits from User; manages the entire system
public class Admin extends User {
    private String adminID;

    public Admin(String adminID, String userID, String name, String email, String password) {
        super(userID, name, email, password);
        this.adminID = adminID;
    }

    // Getter
    public String getAdminID() { return adminID; }

    @Override
    public boolean login(String email, String password) {
        if (getEmail().equals(email) && getPassword().equals(password)) {
            System.out.println("Admin " + getName() + " logged in.");
            return true;
        }
        System.out.println("Admin login failed.");
        return false;
    }

    @Override
    public void logout() {
        System.out.println("Admin " + getName() + " logged out.");
    }

    public void manageUsers(String userDetails) {
        System.out.println("Admin managing user: " + userDetails);
    }

    public void monitorSystem() {
        System.out.println("Admin " + getName() + " is monitoring the system...");
        System.out.println("System status: All services running normally.");
    }

    @Override
    public String toString() {
        return "Admin[ID=" + adminID + ", Name=" + getName() + "]";
    }
}
