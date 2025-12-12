package edu.najah.cap.advance.assignments.assignment2.proxy;

import edu.najah.cap.advance.assignments.assignment2.Dashboard;
import edu.najah.cap.advance.assignments.assignment2.Event;
import edu.najah.cap.advance.assignments.assignment2.Logger;
import edu.najah.cap.advance.assignments.assignment2.api.IEventProcessor;

public class EventProcessorProxy implements IEventProcessor {

    private final IEventProcessor real;
    private final Dashboard dashboard;
    private final Logger logger;

    public EventProcessorProxy(IEventProcessor real, Dashboard dashboard, Logger logger) {
        this.real = real;
        this.dashboard = dashboard;
        this.logger = logger;
    }

    @Override
public void process(Event e) {
    if (e.getPayload() == null || e.getPayload().isEmpty()) {
        System.out.println("Invalid event");
        return;
    }

    if (e.getId() == null) {
        String base = e.getPayload();
        if (e.isAddMetadata()) base = "META(" + e.getMetadata() + ")::" + base;
        if (e.isEncrypt()) base = "ENC(" + base + ")";
        if (e.isCompress()) base = "CMP(" + base + ")";
        e.setId(System.currentTimeMillis() + "-" + Math.abs(base.hashCode()));
    }

    dashboard.updateMetrics(e);
    logger.log(e);

    real.process(e);
}
}