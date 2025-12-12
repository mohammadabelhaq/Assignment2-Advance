package edu.najah.cap.advance.assignments.assignment2.processing;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class MetadataTransform implements DataTransform {
    @Override
    public String apply(Event e, String data) {
        if (!e.isAddMetadata()) return data;
        return "META(" + e.getMetadata() + ")::" + data;
    }
}
