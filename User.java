package software;

public class User {
    private int id;
    private String name;
    private String role;  // QA / Dev / Manager
    private String email;

    public User(int id, String name, String role, String email) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public void display() {
        System.out.println("User ID: " + id + ", Name: " + name + ", Role: " + role + ", Email: " + email);
    }
}

// -------- Manager subclass --------
class Manager extends User {
    public Manager(int id, String name, String email) {
        super(id, name, "Manager", email);
    }

    public void approveIssue(Issue issue) {
        System.out.println("Manager " + getName() + " approved issue " + issue.getIssueId());
    }

    @Override
    public void display() {
        System.out.println("Manager ID: " + getId() + ", Name: " + getName() + ", Email: " + getEmail());
    }
}
