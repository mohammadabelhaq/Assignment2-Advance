package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.api.IEventProcessor;
import edu.najah.cap.advance.assignments.assignment2.handlers.DefaultEventHandler;
import edu.najah.cap.advance.assignments.assignment2.handlers.EventHandler;
import edu.najah.cap.advance.assignments.assignment2.processing.TransformPipeline;

import java.util.Map;

public class EventProcessor implements IEventProcessor {

    private final Database database;
    private final TransformPipeline pipeline;
    private final Map<String, EventHandler> handlers;
    private final EventHandler defaultHandler = new DefaultEventHandler();

    public EventProcessor(Database database, TransformPipeline pipeline, Map<String, EventHandler> handlers) {
        this.database = database;
        this.pipeline = pipeline;
        this.handlers = handlers;
    }

    @Override
    public void process(Event e) {
        String data = pipeline.run(e);

        // keep id stable if already set by proxy or elsewhere
        if (e.getId() == null) {
            e.setId(System.currentTimeMillis() + "-" + Math.abs(data.hashCode()));
        }

        database.save(e.getId(), data);

        EventHandler h = handlers.getOrDefault(e.getType(), defaultHandler);
        h.handle(e);
    }
}
