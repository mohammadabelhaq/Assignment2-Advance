package edu.najah.cap.advance.assignments.assignment2.handlers;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class UserEventHandler implements EventHandler {
    @Override
    public void handle(Event e) {
        System.out.println("[USER] user-specific step for " + e.getId());
    }
}
