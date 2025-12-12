package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.api.IEventProcessor;
import edu.najah.cap.advance.assignments.assignment2.handlers.*;
import edu.najah.cap.advance.assignments.assignment2.processing.*;
import edu.najah.cap.advance.assignments.assignment2.proxy.EventProcessorProxy;
import edu.najah.cap.advance.assignments.assignment2.pool.ConnectionPool;
import edu.najah.cap.advance.assignments.assignment2.prototype.EventPrototypeRegistry;
import edu.najah.cap.advance.assignments.assignment2.prototype.PrototypeEvent;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class App {
    public static void main(String[] args) {

        // Connection Pool DB
        Database database = new PoolDatabase(new ConnectionPool(3));

        Dashboard dashboard = new Dashboard();
        Logger logger = new Logger();

        // Transform pipeline (Strategy)
        TransformPipeline pipeline = new TransformPipeline(Arrays.asList(
                new MetadataTransform(),
                new EncryptTransform(),
                new CompressTransform()
        ));

        // Handlers (Strategy)
        Map<String, EventHandler> handlers = new HashMap<String, EventHandler>();
        handlers.put("SECURITY", new SecurityEventHandler());
        handlers.put("USER", new UserEventHandler());
        handlers.put("SYSTEM", new SystemEventHandler());

        IEventProcessor core = new EventProcessor(database, pipeline, handlers);
        IEventProcessor processor = new EventProcessorProxy(core, dashboard, logger);

        // Prototype
        EventPrototypeRegistry reg = new EventPrototypeRegistry();

        PrototypeEvent securityTemplate = new PrototypeEvent("SECURITY", "");
        securityTemplate.setEncrypt(true);
        securityTemplate.setCompress(true);
        securityTemplate.setAddMetadata(true);
        securityTemplate.setMetadata("m1");
        reg.register("SECURITY_DEFAULT", securityTemplate);

        Event e = reg.create("SECURITY_DEFAULT", "hello");

        processor.process(e);
    }
}
