package edu.najah.cap.advance.assignments.assignment2.processing;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class CompressTransform implements DataTransform {
    @Override
    public String apply(Event e, String data) {
        if (!e.isCompress()) return data;
        return "CMP(" + data + ")";
    }
}
