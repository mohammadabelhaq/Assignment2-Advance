package edu.najah.cap.advance.assignments.assignment2.processing;

import edu.najah.cap.advance.assignments.assignment2.Event;

public interface DataTransform {
    String apply(Event e, String data);
}
