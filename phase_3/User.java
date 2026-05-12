// User.java - Base class for all users in the system
public class User {
    private String userID;
    private String name;
    private String email;
    private String password;

    public User(String userID, String name, String email, String password) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Getters
    public String getUserID() { return userID; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    public boolean login(String email, String password) {
        if (this.email.equals(email) && this.password.equals(password)) {
            System.out.println(name + " logged in successfully.");
            return true;
        }
        System.out.println("Login failed. Invalid credentials.");
        return false;
    }

    public void logout() {
        System.out.println(name + " logged out successfully.");
    }

    @Override
    public String toString() {
        return "User[ID=" + userID + ", Name=" + name + ", Email=" + email + "]";
    }
}
