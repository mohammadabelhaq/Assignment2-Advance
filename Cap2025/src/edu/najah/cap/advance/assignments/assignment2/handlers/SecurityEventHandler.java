package edu.najah.cap.advance.assignments.assignment2.handlers;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class SecurityEventHandler implements EventHandler {
    @Override
    public void handle(Event e) {
        System.out.println("[SECURITY] extra analysis for " + e.getId());
        System.out.println("[SecurityMonitor] alert for " + e.getId());
    }
}
