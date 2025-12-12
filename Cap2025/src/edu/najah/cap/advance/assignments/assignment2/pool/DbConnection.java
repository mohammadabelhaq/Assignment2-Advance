package edu.najah.cap.advance.assignments.assignment2.pool;

public class DbConnection {
    private final String id;

    public DbConnection(String id) {
        this.id = id;
    }

    public void execute(String query) {
        System.out.println("[" + id + "] " + query);
    }
}
