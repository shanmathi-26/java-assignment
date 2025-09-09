package software;

public abstract class Issue {
    private int issueId;
    private String title;
    private String description;
    private String severity;  // LOW, MEDIUM, HIGH, CRITICAL
    private String status;    // NEW, IN_PROGRESS, RESOLVED, CLOSED
    private User assignee;

    public Issue(int issueId, String title, String description, String severity) {
        this.issueId = issueId;
        this.title = title;
        this.description = description;
        this.severity = severity;
        this.status = "NEW";
    }

    public int getIssueId() { return issueId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSeverity() { return severity; }
    public String getStatus() { return status; }
    public User getAssignee() { return assignee; }

    public void setStatus(String status) { this.status = status; }
    public void setAssignee(User assignee) { this.assignee = assignee; }

    public abstract void display();
}

// -------- Bug subclass --------
class Bug extends Issue {
    public Bug(int issueId, String title, String description, String severity) {
        super(issueId, title, description, severity);
    }

    @Override
    public void display() {
        System.out.println("Bug [ID: " + getIssueId() + ", Title: " + getTitle() +
            ", Severity: " + getSeverity() + ", Status: " + getStatus() +
            ", Assignee: " + (getAssignee() != null ? getAssignee().getName() : "Unassigned") + "]");
    }
}

// -------- Task subclass --------
class Task extends Issue {
    public Task(int issueId, String title, String description, String severity) {
        super(issueId, title, description, severity);
    }

    @Override
    public void display() {
        System.out.println("Task [ID: " + getIssueId() + ", Title: " + getTitle() +
            ", Severity: " + getSeverity() + ", Status: " + getStatus() +
            ", Assignee: " + (getAssignee() != null ? getAssignee().getName() : "Unassigned") + "]");
    }
}
