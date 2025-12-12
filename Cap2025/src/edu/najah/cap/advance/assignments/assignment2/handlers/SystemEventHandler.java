package edu.najah.cap.advance.assignments.assignment2.handlers;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class SystemEventHandler implements EventHandler {
    @Override
    public void handle(Event e) {
        System.out.println("[SYSTEM] system audit log " + e.getId());
    }
}
