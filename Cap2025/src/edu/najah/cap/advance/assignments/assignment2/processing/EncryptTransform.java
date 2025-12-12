package edu.najah.cap.advance.assignments.assignment2.processing;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class EncryptTransform implements DataTransform {
    @Override
    public String apply(Event e, String data) {
        if (!e.isEncrypt()) return data;
        return "ENC(" + data + ")";
    }
}
