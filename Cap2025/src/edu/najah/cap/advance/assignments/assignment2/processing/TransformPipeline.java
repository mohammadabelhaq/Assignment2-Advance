package edu.najah.cap.advance.assignments.assignment2.processing;

import edu.najah.cap.advance.assignments.assignment2.Event;
import java.util.List;

public class TransformPipeline {
    private final List<DataTransform> transforms;

    public TransformPipeline(List<DataTransform> transforms) {
        this.transforms = transforms;
    }

    public String run(Event e) {
        String data = e.getPayload();
        for (DataTransform t : transforms) {
            data = t.apply(e, data);
        }
        return data;
    }
}
