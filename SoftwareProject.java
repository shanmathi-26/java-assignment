package software;

import java.util.ArrayList;
import java.util.List;

public class SoftwareProject {
    private int projectId;
    private String name;
    private String repoUrl;
    private List<Issue> backlog;
    private List<User> team;

    public SoftwareProject(int projectId, String name, String repoUrl) {
        this.projectId = projectId;
        this.name = name;
        this.repoUrl = repoUrl;
        this.backlog = new ArrayList<>();
        this.team = new ArrayList<>();
    }

    public void addIssue(Issue issue) {
        backlog.add(issue);
    }

    public void addUser(User user) {
        team.add(user);
    }

    public void displayDashboard() {
        System.out.println("\n=== Project Dashboard ===");
        System.out.println("Project: " + name + " (ID: " + projectId + ")");
        System.out.println("Repository: " + repoUrl);

        System.out.println("\nTeam Members:");
        for (User u : team) {
            u.display();
        }

        System.out.println("\nIssues:");
        for (Issue i : backlog) {
            i.display();
        }
        System.out.println("=========================");
    }

    public void listBySeverity(String severity) {
        System.out.println("\nIssues with severity: " + severity);
        for (Issue i : backlog) {
            if (i.getSeverity().equalsIgnoreCase(severity)) {
                i.display();
            }
        }
    }

    public List<Issue> getBacklog() { return backlog; }
}

// -------- Service class --------
class IssueTrackerService {
    private List<Issue> issues;

    public IssueTrackerService() {
        issues = new ArrayList<>();
    }

    public Issue createIssue(int id, String title, String desc, String severity, String type) {
        Issue issue;
        if ("Bug".equalsIgnoreCase(type)) {
            issue = new Bug(id, title, desc, severity);
        } else {
            issue = new Task(id, title, desc, severity);
        }
        issues.add(issue);
        System.out.println("Created new " + type + " with ID " + id);
        return issue;
    }

    public Issue createIssue(int id, String title, String desc, String severity, String type, List<String> tags) {
        Issue issue = createIssue(id, title, desc, severity, type);
        System.out.println("Tags: " + tags);
        return issue;
    }

    public void assignTo(Issue issue, User user) {
        issue.setAssignee(user);
        System.out.println("Assigned issue " + issue.getIssueId() + " to " + user.getName());
    }

    public void changeStatus(Issue issue, String newStatus) {
        issue.setStatus(newStatus);
        System.out.println("Issue " + issue.getIssueId() + " status changed to " + newStatus);
    }
}

