package edu.najah.cap.advance.assignments.assignment2.prototype;

import java.util.HashMap;
import java.util.Map;

public class EventPrototypeRegistry {

    private final Map<String, PrototypeEvent> templates = new HashMap<String, PrototypeEvent>();

    public void register(String name, PrototypeEvent template) {
        templates.put(name, template);
    }

    public PrototypeEvent create(String name, String payloadOverride) {
        PrototypeEvent base = templates.get(name);
        if (base == null) return null;

        PrototypeEvent e = base.clone();
        if (payloadOverride != null) e.setPayload(payloadOverride);
        return e;
    }
}
