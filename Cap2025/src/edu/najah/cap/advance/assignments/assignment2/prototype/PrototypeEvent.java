package edu.najah.cap.advance.assignments.assignment2.prototype;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class PrototypeEvent extends Event implements Cloneable {

    public PrototypeEvent(String type, String payload) {
        super(type, payload);
    }

    @Override
    public PrototypeEvent clone() {
        PrototypeEvent copy = new PrototypeEvent(getType(), getPayload());
        copy.setEncrypt(isEncrypt());
        copy.setCompress(isCompress());
        copy.setAddMetadata(isAddMetadata());
        copy.setMetadata(getMetadata());
        // id intentionally not copied
        return copy;
    }
}
