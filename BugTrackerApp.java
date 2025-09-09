package software;

import java.util.Arrays;

public class BugTrackerApp {
    public static void main(String[] args) {
        // Create Users
        User qa = new User(1, "Alice", "QA", "alice@example.com");
        User dev = new User(2, "Bob", "Dev", "bob@example.com");
        Manager mgr = new Manager(3, "Charlie", "charlie@example.com");

        // Create SoftwareProject
        SoftwareProject project = new SoftwareProject(101, "BugTracker", "https://github.com/example/BugTracker");

        // Add users to project team
        project.addUser(qa);
        project.addUser(dev);
        project.addUser(mgr);

        // Create IssueTrackerService
        IssueTrackerService tracker = new IssueTrackerService();

        // Create Issues
        Issue bug1 = tracker.createIssue(1001, "NullPointerException on login", "Occurs when logging in without username", "HIGH", "Bug");
        Issue task1 = tracker.createIssue(1002, "Update README", "Add installation instructions", "LOW", "Task", Arrays.asList("documentation", "low-priority"));

        // Add issues to project backlog
        project.addIssue(bug1);
        project.addIssue(task1);

        // Assign issues
        tracker.assignTo(bug1, dev);
        tracker.assignTo(task1, qa);

        // Change status through workflow
        tracker.changeStatus(bug1, "IN_PROGRESS");
        tracker.changeStatus(bug1, "RESOLVED");
        tracker.changeStatus(bug1, "CLOSED");

        // Manager approves issue
        mgr.approveIssue(bug1);

        // Print project dashboard
        project.displayDashboard();

        // List issues by severity
        project.listBySeverity("HIGH");
        project.listBySeverity("LOW");
    }
}
