package barterzone.models;

public class Trader extends User {
    private String fullName;
    private String email;
    private String contact;
    private String location;
    private String status;
    
    public Trader() {
        super();
    }
    
    public Trader(int id, String username, String password, String fullName, 
                  String email, String contact, String location, String status) {
        super(id, username, password);
        this.fullName = fullName;
        this.email = email;
        this.contact = contact;
        this.location = location;
        this.status = status;
    }
    
    // Getters and setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}